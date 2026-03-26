package com.teils.feature.loan.details.presentation.screens.loandetails.ext

import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorConfig
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorMode
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.PaymentType
import java.math.BigDecimal

private val DEFAULT_LOAN_CALCULATOR_MAX_AMOUNT = BigDecimal(1_000_000)
private const val DEFAULT_LOAN_CALCULATOR_MAX_DURATION = 10

internal val LoanModel.calculatorConfig: LoanCalculatorConfig
    get() = LoanCalculatorConfig(
        name,
        paymentType.loanCalculatorMode,
        maximumAmount?.value ?: DEFAULT_LOAN_CALCULATOR_MAX_AMOUNT,
        maximumDurationYears ?: DEFAULT_LOAN_CALCULATOR_MAX_DURATION,
        interestRate,
    )

private val PaymentType.loanCalculatorMode
    get() = when (this) {
        PaymentType.ANNUITY -> LoanCalculatorMode.ANNUITY
        PaymentType.DIFFERENTIATED -> LoanCalculatorMode.DIFFERENTIATED
    }