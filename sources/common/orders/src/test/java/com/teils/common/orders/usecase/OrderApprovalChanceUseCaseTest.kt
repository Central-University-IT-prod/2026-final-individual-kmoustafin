package com.teils.common.orders.usecase

import com.teils.common.orders.domain.approvalchance.OrderApprovalChance
import com.teils.common.orders.domain.approvalchance.OrderApprovalChanceUseCase
import com.teils.common.orders.domain.approvalchance.OrderApprovalChanceUseCaseImpl
import com.teils.core.loans.domain.calculator.LoanCalculatorUseCase
import io.mockk.every
import io.mockk.mockk
import org.junit.Test
import java.math.BigDecimal
import kotlin.test.assertEquals

class OrderApprovalChanceUseCaseTest {

    private val loanCalculator: LoanCalculatorUseCase = mockk()
    private val useCase: OrderApprovalChanceUseCase = OrderApprovalChanceUseCaseImpl(loanCalculator)

    @Test
    fun calculateApprovalChance_shouldReturnHigh_whenMonthlyPaymentLessThan40PercentOfIncome() {
        // GIVEN
        val loanAmount = BigDecimal(100_000)
        val durationYears = 5
        val interestRate = 10.0f
        val monthlyIncome = BigDecimal(10_000)

        every {
            loanCalculator.calculateAnnuityPayment(loanAmount, durationYears, interestRate)
        } returns BigDecimal(3_500)

        // WHEN
        val chance =
            useCase.calculateApprovalChance(loanAmount, durationYears, interestRate, monthlyIncome)

        // THEN
        assertEquals(OrderApprovalChance.HIGH, chance)
    }

    @Test
    fun calculateApprovalChance_shouldReturnMedium_whenMonthlyPaymentBetween40And50PercentOfIncome() {
        // GIVEN
        val loanAmount = BigDecimal(120_000)
        val durationYears = 5
        val interestRate = 10.0f
        val monthlyIncome = BigDecimal(10_000)

        every {
            loanCalculator.calculateAnnuityPayment(loanAmount, durationYears, interestRate)
        } returns BigDecimal(4_500)

        // WHEN
        val chance =
            useCase.calculateApprovalChance(loanAmount, durationYears, interestRate, monthlyIncome)

        // THEN
        assertEquals(OrderApprovalChance.MEDIUM, chance)
    }

    @Test
    fun calculateApprovalChance_shouldReturnLow_whenMonthlyPayment50PercentOrMoreOfIncome() {
        // GIVEN
        val loanAmount = BigDecimal(150_000)
        val durationYears = 5
        val interestRate = 10.0f
        val monthlyIncome = BigDecimal(10_000)

        every {
            loanCalculator.calculateAnnuityPayment(loanAmount, durationYears, interestRate)
        } returns BigDecimal(5_500)

        // WHEN
        val chance =
            useCase.calculateApprovalChance(loanAmount, durationYears, interestRate, monthlyIncome)

        // THEN
        assertEquals(OrderApprovalChance.LOW, chance)
    }

    @Test
    fun calculateApprovalChance_withZeroIncome_shouldReturnLow() {
        // GIVEN
        val loanAmount = BigDecimal(100_000)
        val durationYears = 5
        val interestRate = 10.0f
        val monthlyIncome = BigDecimal.ZERO

        every {
            loanCalculator.calculateAnnuityPayment(loanAmount, durationYears, interestRate)
        } returns BigDecimal(3_000)

        // WHEN
        val chance =
            useCase.calculateApprovalChance(loanAmount, durationYears, interestRate, monthlyIncome)

        // THEN
        assertEquals(OrderApprovalChance.LOW, chance)
    }
}