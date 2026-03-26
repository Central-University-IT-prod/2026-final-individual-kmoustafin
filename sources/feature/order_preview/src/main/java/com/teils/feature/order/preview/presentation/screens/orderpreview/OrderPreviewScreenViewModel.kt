package com.teils.feature.order.preview.presentation.screens.orderpreview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.currency.domain.repository.CurrencyConverterRepository
import com.teils.common.loans.domain.repository.LoansRepository
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.core.vibration.presentation.ProdVibratorMode
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.math.RoundingMode

@HiltViewModel(assistedFactory = OrderPreviewScreenViewModel.Factory::class)
internal class OrderPreviewScreenViewModel @AssistedInject constructor(
    @Assisted private val orderId: Long,
    private val ordersRepository: OrdersRepository,
    private val currencyConverterRepository: CurrencyConverterRepository,
    private val loansRepository: LoansRepository,
    private val vibrator: ProdVibrator,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(orderId: Long): OrderPreviewScreenViewModel
    }

    private val _order = MutableStateFlow<OrderModel?>(null)
    val order: StateFlow<OrderModel?> = _order

    private val _loanInfo = MutableStateFlow<LoanModel?>(null)
    val loanInfo: StateFlow<LoanModel?> = _loanInfo

    private val _showExportBottomSheet = MutableStateFlow(false)
    val showExportBottomSheet: StateFlow<Boolean> = _showExportBottomSheet

    init {
        viewModelScope.launch {
            vibrator.vibrate(ProdVibratorMode.DOUBLE_CLICK)

            withContext(Dispatchers.IO) {
                ordersRepository.getOrderById(orderId)?.let { order ->
                    _loanInfo.value = loansRepository.getLoanByType(order.type.asLoan())
                    _order.value = order.convertMoneyToRub()
                }
            }
        }
    }

    fun showExportBottomSheet() {
        _showExportBottomSheet.value = true
    }

    fun hideExportBottomSheet() {
        _showExportBottomSheet.value = false
    }

    private suspend fun OrderModel.convertMoneyToRub(): OrderModel = copy(
        monthlyIncome = monthlyIncome.convertToRub(RoundingMode.FLOOR),
        loanAmount = loanAmount?.convertToRub(RoundingMode.CEILING),
    )

    private suspend fun MoneyAmount.convertToRub(
        roundingMode: RoundingMode = RoundingMode.HALF_UP,
    ): MoneyAmount {
        if (currency == Currency.RUB) {
            return this.copy(value = value.setScale(0, roundingMode))
        }

        return currencyConverterRepository.convertCurrency(this, Currency.RUB)
            .map { it.copy(value = it.value.setScale(0, roundingMode)) }
            .getOrElse { this.copy(value = value.setScale(0, roundingMode)) }
    }

    private fun OrderType.asLoan(): LoanType = when (this) {
        OrderType.CONSUMER_LOAN -> LoanType.CONSUMER
        OrderType.MORTGAGE_LOAN -> LoanType.MORTGAGE
        OrderType.CAR_LOAN -> LoanType.CAR
        OrderType.CREDIT_CARD -> LoanType.CREDIT_CARD
        OrderType.LEASING -> LoanType.LEASING
    }
}