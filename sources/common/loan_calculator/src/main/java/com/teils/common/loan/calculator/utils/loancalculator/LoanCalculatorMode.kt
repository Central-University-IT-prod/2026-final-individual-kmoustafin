package com.teils.common.loan.calculator.utils.loancalculator

/**
 * #  LoanCalculatorMode
 *
 * Тип платежа по кредиту
 *
 * 1. ANNUITY - равный ежемесячный платеж
 * 2. DIFFERENTIATED - платеж уменьшается со временем
 *
 * **Подробнее:**
 *
 * https://ru.wikipedia.org/wiki/Ипотечный_кредит
 *
 * https://ru.wikipedia.org/wiki/Дифференцированный_платёж
 */
enum class LoanCalculatorMode {
    ANNUITY, DIFFERENTIATED
}