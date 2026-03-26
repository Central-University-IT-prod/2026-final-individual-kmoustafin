package com.teils.common.orders.domain.approvalchance

import java.math.BigDecimal

/**
 * # ApprovalChanceUseCase
 *
 * Отвечает за подсчет вероятности подтверждения кредитной заявки.
 */
interface OrderApprovalChanceUseCase {

    /**
     * Рассчитывает вероятность подтверждения заявки по формуле
     *
     * > Суммая ежемесячного платежа / ежемесячный доход
     *
     * Поддерживается только аннуитетный (равный) ежемесячный платёж.
     */
    fun calculateApprovalChance(
        loanAmount: BigDecimal,
        durationYears: Int,
        interestRate: Float,
        monthlyIncome: BigDecimal,
    ): OrderApprovalChance
}