package com.teils.core.loans.domain.calculator

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

internal class LoanCalculatorUseCaseImpl : LoanCalculatorUseCase {

    private companion object {
        private const val CALCULATOR_MONTHS_IN_YEAR = 12
        private const val CALCULATOR_PERCENT_DIVISOR = 100
        private const val MATH_CONTEXT_PRECISION = 20
    }

    private val calculatorMathContext = MathContext(MATH_CONTEXT_PRECISION, RoundingMode.HALF_UP)

    override fun calculateAnnuityPayment(
        amount: BigDecimal,
        durationYears: Int,
        interestRate: Float,
    ): BigDecimal =
        annuityPayment(
            principal = amount,
            monthlyRate = monthlyRate(interestRate),
            months = durationYears * CALCULATOR_MONTHS_IN_YEAR
        )

    override fun calculateDifferentiatedPayments(
        amount: BigDecimal,
        durationYears: Int,
        interestRate: Float,
    ): Pair<BigDecimal, BigDecimal> =
        differentiatedPayments(
            principal = amount,
            monthlyRate = monthlyRate(interestRate),
            months = durationYears * CALCULATOR_MONTHS_IN_YEAR
        )

    // Ежемесячный процент (годовой процент / 12)
    private fun monthlyRate(interestRate: Float): BigDecimal =
        interestRate.toBigDecimal()
            .divide(CALCULATOR_PERCENT_DIVISOR.toBigDecimal(), calculatorMathContext)
            .divide(CALCULATOR_MONTHS_IN_YEAR.toBigDecimal(), calculatorMathContext)

    /**
     * Рассчитывает аннуитетный (равный) ежемесячный платёж.
     *
     * **Формула:**
     * > A = (S * p / (1 - (1 + p)^(-n))
     *
     * где:
     * - S - сумма кредита [principal]
     * - p - месячная ставка [monthlyRate]
     * - n - количество месяцев [months]
     *
     * Подробнее: [Википедия](https://ru.wikipedia.org/wiki/Ипотечный_кредит)
     */
    private fun annuityPayment(
        principal: BigDecimal,
        monthlyRate: BigDecimal,
        months: Int,
    ): BigDecimal {
        // Если ставка == 0, то все платежи будут равны S / n, тк проценты не начисляются
        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            return principal.divide(months.toBigDecimal(), calculatorMathContext)
        }

        // S * p
        val numerator = principal.multiply(monthlyRate, calculatorMathContext)

        // (1 + p)^(-n)
        val compoundFactor = BigDecimal.ONE.add(monthlyRate, calculatorMathContext)
            .pow(-months, calculatorMathContext)

        // (1 - (1 + p)^(-n))
        val denominator = BigDecimal.ONE.subtract(compoundFactor, calculatorMathContext)

        return numerator.divide(denominator, calculatorMathContext)
    }

    /**
     * Рассчитывает первый и последний дифференцированные платежи.
     *
     * **Формула для месяца m:**
     *
     * > DP(m) = (S / n) + (остаток долга на начало месяца m) * p
     *
     * где:
     * - DP - дифференцированный платеж
     * - S - сумма кредита [principal]
     * - p - месячная ставка [monthlyRate]
     * - n - количество месяцев [months]
     *
     * Подробнее: [Википедия](https://ru.wikipedia.org/wiki/Дифференцированный_платёж)
     */
    private fun differentiatedPayments(
        principal: BigDecimal,
        monthlyRate: BigDecimal,
        months: Int,
    ): Pair<BigDecimal, BigDecimal> {
        // S / n
        val principalPart = principal.divide(months.toBigDecimal(), calculatorMathContext)

        // Если ставка == 0, то оба платежа будут равны S / n, тк проценты не начисляются
        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            return principalPart to principalPart
        }

        // S * p (первый месяц => остаток == вся сумма долга)
        val firstInterest = principal.multiply(monthlyRate, calculatorMathContext)

        // (S / n) * p (последний месяц => остаток == один месячный платеж)
        val lastInterest = principalPart.multiply(monthlyRate, calculatorMathContext)

        // Платеж = основная часть + проценты
        val firstPayment = principalPart.add(firstInterest, calculatorMathContext)
        val lastPayment = principalPart.add(lastInterest, calculatorMathContext)

        return firstPayment to lastPayment
    }
}