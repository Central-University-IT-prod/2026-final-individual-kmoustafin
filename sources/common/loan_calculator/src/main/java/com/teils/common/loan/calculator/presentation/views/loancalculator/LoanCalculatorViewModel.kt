package com.teils.common.loan.calculator.presentation.views.loancalculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorConfig
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorMode
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorResult
import com.teils.core.loans.domain.calculator.LoanCalculatorUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.math.BigDecimal

@HiltViewModel(assistedFactory = LoanCalculatorViewModel.Factory::class)
internal class LoanCalculatorViewModel @AssistedInject constructor(
    @Assisted private val config: LoanCalculatorConfig,
    private val loanCalculatorUseCase: LoanCalculatorUseCase,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(config: LoanCalculatorConfig): LoanCalculatorViewModel
    }

    private val _result = MutableStateFlow<LoanCalculatorResult?>(null)
    val result: StateFlow<LoanCalculatorResult?> = _result

    private val _selectedDurationYears = MutableStateFlow(config.defaultSelectedDurationYears)
    val selectedDurationYears: StateFlow<Int> = _selectedDurationYears

    private val _selectedAmount = MutableStateFlow(config.defaultSelectedAmount)
    val selectedAmount: StateFlow<BigDecimal> = _selectedAmount

    init {
        recalculate()
    }

    fun updateSelectedAmount(value: BigDecimal) {
        _selectedAmount.value = value
        recalculate()
    }

    fun updateSelectedNumberOfYears(value: Int) {
        _selectedDurationYears.value = value
        recalculate()
    }

    private fun recalculate() = viewModelScope.launch {
        _result.value = when (config.mode) {
            LoanCalculatorMode.ANNUITY -> config.calculateAnnuityPayment()
            LoanCalculatorMode.DIFFERENTIATED -> config.calculateDifferentiatedPayments()
        }
    }

    private fun LoanCalculatorConfig.calculateAnnuityPayment() =
        LoanCalculatorResult.AnnuityPayment(
            loanCalculatorUseCase.calculateAnnuityPayment(
                amount = selectedAmount.value,
                durationYears = selectedDurationYears.value,
                interestRate = this.interestRate,
            )
        )

    private fun LoanCalculatorConfig.calculateDifferentiatedPayments() =
        loanCalculatorUseCase.calculateDifferentiatedPayments(
            amount = selectedAmount.value,
            durationYears = selectedDurationYears.value,
            interestRate = this.interestRate,
        ).let { LoanCalculatorResult.DifferentiatedPayments(it.first, it.second) }
}