package com.teils.common.loan.calculator.utils.loancalculator

import java.math.BigDecimal

internal sealed interface LoanCalculatorResult {

    data class AnnuityPayment(val monthlyPayment: BigDecimal) : LoanCalculatorResult

    data class DifferentiatedPayments(
        val firstPayment: BigDecimal,
        val lastPayment: BigDecimal
    ) : LoanCalculatorResult
}