package com.teils.core.loans.domain.calculator

import java.math.BigDecimal

/**
 * # LoanCalculator
 *
 * Содержит логику расчёта прогнозируемого ежемесячного платежа.
 */
interface LoanCalculatorUseCase {

    /**
     * Рассчитывает аннуитетный (равный) ежемесячный платёж.
     *
     * @param amount Сумма кредита
     * @param interestRate Годовая ставка в процентах (например, 12.5)
     * @param durationYears Срок кредита в годах
     * @return Ежемесячный платёж
     */
    fun calculateAnnuityPayment(
        amount: BigDecimal,
        durationYears: Int,
        interestRate: Float,
    ): BigDecimal

    /**
     * Рассчитывает дифференцированный платёж.
     *
     * @param amount Сумма кредита
     * @param interestRate Годовая ставка в процентах
     * @param durationYears Срок кредита в годах
     * @return Pair<первый платёж, последний платёж>
     */
    fun calculateDifferentiatedPayments(
        amount: BigDecimal,
        durationYears: Int,
        interestRate: Float,
    ): Pair<BigDecimal, BigDecimal>
}