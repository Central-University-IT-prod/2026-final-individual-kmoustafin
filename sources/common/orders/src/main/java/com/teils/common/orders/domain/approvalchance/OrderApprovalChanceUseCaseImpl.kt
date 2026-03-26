package com.teils.common.orders.domain.approvalchance

import com.teils.core.loans.domain.calculator.LoanCalculatorUseCase
import java.math.BigDecimal
import java.math.RoundingMode
import javax.inject.Inject

internal class OrderApprovalChanceUseCaseImpl @Inject constructor(
    private val loanCalculatorUseCase: LoanCalculatorUseCase,
) : OrderApprovalChanceUseCase {

    companion object {
        private const val PAYMENT_INCOME_RATIO_ROUNDING_SCALE = 4
        private val HUNDRED_PERCENT = 100.toBigDecimal()
        private val LOW_APPROVAL_CHANGE_BREAK_POINT = 50.toBigDecimal()
        private val MEDIUM_APPROVAL_CHANGE_BREAK_POINT = 40.toBigDecimal()
    }

    override fun calculateApprovalChance(
        loanAmount: BigDecimal,
        durationYears: Int,
        interestRate: Float,
        monthlyIncome: BigDecimal,
    ): OrderApprovalChance {
        val monthlyPayment = loanCalculatorUseCase.calculateAnnuityPayment(
            loanAmount,
            durationYears,
            interestRate
        )

        val paymentIncomeRatio = monthlyPayment
            .takeIf { monthlyIncome > BigDecimal.ZERO }
            ?.divide(monthlyIncome, PAYMENT_INCOME_RATIO_ROUNDING_SCALE, RoundingMode.HALF_UP)
            ?.multiply(HUNDRED_PERCENT)

        return when {
            (paymentIncomeRatio == null || paymentIncomeRatio >= LOW_APPROVAL_CHANGE_BREAK_POINT) ->
                OrderApprovalChance.LOW

            (paymentIncomeRatio > MEDIUM_APPROVAL_CHANGE_BREAK_POINT) ->
                OrderApprovalChance.MEDIUM

            else -> OrderApprovalChance.HIGH
        }
    }
}