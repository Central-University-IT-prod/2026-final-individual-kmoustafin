package com.teils.common.loan.calculator.utils.loancalculator

import java.math.BigDecimal

/**
 * #  LoanCalculatorConfig
 *
 * Конфигурация калькулятора платежей по кредиту
 *
 * @param loanName название кредита
 * @param mode тип платежа (аннуентный/дифференцированный)
 * @param maxAmount максимальная сумма займа
 * @param maxDurationYears максимальная длительность займа
 * @param interestRate ставка по кредиту
 * @param defaultSelectedDurationYears значение длительности кредита по умолчанию
 * @param defaultSelectedAmount значение суммы кредита по умолчанию
 */
data class LoanCalculatorConfig(
    val loanName: String,
    val mode: LoanCalculatorMode,
    val maxAmount: BigDecimal,
    val maxDurationYears: Int,
    val interestRate: Float,
    val defaultSelectedDurationYears: Int = 1,
    val defaultSelectedAmount: BigDecimal = BigDecimal(25_000),
)