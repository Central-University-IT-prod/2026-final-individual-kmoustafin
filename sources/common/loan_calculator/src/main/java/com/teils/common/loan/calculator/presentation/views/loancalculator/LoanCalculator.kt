package com.teils.common.loan.calculator.presentation.views.loancalculator

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorConfig

/**
 * #  LoanCalculator
 *
 * Калькулятор платежа для кредитов.
 *
 * @param accentColor цвет интерактивных компонентов на виджете
 * @param config данные о займе (тип платежа, ставка, максимальная сумма и срок)
 * @param modifier модификатор Compose
 */
@Composable
fun LoanCalculator(
    accentColor: Color,
    config: LoanCalculatorConfig,
    modifier: Modifier = Modifier,
) {
    LoanCalculatorView(accentColor, config, modifier)
}