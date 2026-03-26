package com.teils.feature.order.details.presentation.screens.orderdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.currency.domain.repository.CurrencyConverterRepository
import com.teils.common.loans.domain.repository.LoansRepository
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.orders.domain.approvalchance.OrderApprovalChance
import com.teils.common.orders.domain.approvalchance.OrderApprovalChanceUseCase
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.math.RoundingMode

@HiltViewModel(assistedFactory = OrderDetailsScreenViewModel.Factory::class)
internal class OrderDetailsScreenViewModel @AssistedInject constructor(
    @Assisted private val orderId: Long,
    private val ordersRepository: OrdersRepository,
    private val loansRepository: LoansRepository,
    private val currencyConverterRepository: CurrencyConverterRepository,
    private val orderApprovalChanceUseCase: OrderApprovalChanceUseCase,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(orderId: Long): OrderDetailsScreenViewModel
    }

    private val _order = MutableStateFlow<OrderModel?>(null)
    val order: StateFlow<OrderModel?> = _order

    private val _similarOrders = MutableStateFlow<List<OrderModel>>(emptyList())
    val similarOrders: StateFlow<List<OrderModel>> = _similarOrders

    private val _loanInfo = MutableStateFlow<LoanModel?>(null)
    val loanInfo: StateFlow<LoanModel?> = _loanInfo

    private val _approvalChance = MutableStateFlow<OrderApprovalChance?>(null)
    val approvalChance: StateFlow<OrderApprovalChance?> = _approvalChance

    private val _showExportBottomSheet = MutableStateFlow(false)
    val showExportBottomSheet: StateFlow<Boolean> = _showExportBottomSheet

    init {
        loadOrderInfo()
    }

    private fun loadOrderInfo() = viewModelScope.launch(Dispatchers.IO) {
        val order = ordersRepository.getOrderById(orderId) ?: return@launch
        val similarOrders = ordersRepository.getSimilarOrdersById(orderId)
        _loanInfo.value = loansRepository.getLoanByType(order.type.asLoan())

        val convertedOrderDeferred = async { order.convertMoneyToRub() }
        val similarOrdersDeferred = async { similarOrders.map { it.convertMoneyToRub() } }

        _order.value = convertedOrderDeferred.await()
        _similarOrders.value = similarOrdersDeferred.await()
        _loanInfo.value?.let { loanInfo ->
            _approvalChance.value = order.calculateApprovalChance(loanInfo)
        }
    }

    fun deleteOrder() = viewModelScope.launch(Dispatchers.IO) {
        order.value?.let { ordersRepository.deleteOrderById(it.id) }
    }

    fun showExportBottomSheet() {
        _showExportBottomSheet.value = true
    }

    fun hideExportBottomSheet() {
        _showExportBottomSheet.value = false
    }

    private fun OrderType.asLoan(): LoanType = when (this) {
        OrderType.CONSUMER_LOAN -> LoanType.CONSUMER
        OrderType.MORTGAGE_LOAN -> LoanType.MORTGAGE
        OrderType.CAR_LOAN -> LoanType.CAR
        OrderType.CREDIT_CARD -> LoanType.CREDIT_CARD
        OrderType.LEASING -> LoanType.LEASING
    }

    private fun OrderModel.calculateApprovalChance(loan: LoanModel): OrderApprovalChance? {
        val loanAmount = loanAmount ?: return null
        val durationYears = loanDurationYears ?: return null

        if (type == OrderType.CREDIT_CARD) return null

        return orderApprovalChanceUseCase.calculateApprovalChance(
            loanAmount = loanAmount.value,
            durationYears = durationYears,
            interestRate = loan.interestRate,
            monthlyIncome = monthlyIncome.value
        )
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
}