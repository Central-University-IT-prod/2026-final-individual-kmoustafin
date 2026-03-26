package com.teils.core.loans.usecase

import com.teils.core.loans.domain.calculator.LoanCalculatorUseCase
import com.teils.core.loans.domain.calculator.LoanCalculatorUseCaseImpl
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.test.assertEquals

class LoanCalculatorUseCaseTest {

    private val calculator: LoanCalculatorUseCase = LoanCalculatorUseCaseImpl()

    @Test
    fun calculateAnnuityPayment_shouldReturnCorrectMonthlyPayment() {
        // GIVEN
        val amount = BigDecimal("120000")
        val years = 1
        val rate = 12.0f

        // WHEN
        val payment = calculator.calculateAnnuityPayment(amount, years, rate)

        // THEN
        assertEquals(
            BigDecimal("10661.85").setScale(2, RoundingMode.HALF_UP),
            payment.setScale(2, RoundingMode.HALF_UP)
        )
    }

    @Test
    fun calculateDifferentiatedPayments_shouldReturnCorrectFirstAndLastPayments() {
        // GIVEN
        val amount = BigDecimal("120000")
        val years = 1
        val rate = 12.0f

        // WHEN
        val (first, last) = calculator.calculateDifferentiatedPayments(amount, years, rate)

        // THEN
        assertEquals(
            BigDecimal("11200.00").setScale(2, RoundingMode.HALF_UP),
            first.setScale(2, RoundingMode.HALF_UP)
        )
        assertEquals(
            BigDecimal("10100.00").setScale(2, RoundingMode.HALF_UP),
            last.setScale(2, RoundingMode.HALF_UP)
        )
    }

    @Test
    fun calculateAnnuityPayment_withZeroInterest_shouldReturnEqualMonthlyPayments() {
        // GIVEN
        val amount = BigDecimal("120000")
        val years = 1
        val rate = 0.0f

        // WHEN
        val payment = calculator.calculateAnnuityPayment(amount, years, rate)

        // THEN
        assertEquals(
            BigDecimal("10000.00").setScale(2, RoundingMode.HALF_UP),
            payment.setScale(2, RoundingMode.HALF_UP)
        )
    }

    @Test
    fun calculateDifferentiatedPayments_withZeroInterest_shouldReturnEqualFirstAndLastPayments() {
        // GIVEN
        val amount = BigDecimal("120000")
        val years = 1
        val rate = 0.0f

        // WHEN
        val (first, last) = calculator.calculateDifferentiatedPayments(amount, years, rate)

        // THEN
        assertEquals(
            BigDecimal("10000.00").setScale(2, RoundingMode.HALF_UP),
            first.setScale(2, RoundingMode.HALF_UP)
        )
        assertEquals(
            BigDecimal("10000.00").setScale(2, RoundingMode.HALF_UP),
            last.setScale(2, RoundingMode.HALF_UP)
        )
    }
}