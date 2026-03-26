package com.teils.feature.loans.presentation.screens.loans

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import com.teils.common.loans.utils.loan.LoanType

/**
 * # Экран Кредиты (главная)
 *
 * Отображает список из предложенных займов.
 */
@Composable
fun LoansScreen(
    navigateToLoanDetailsScreen: (LoanType) -> Unit,
    contentPadding: PaddingValues,
) {
    LoansScreenView(navigateToLoanDetailsScreen, contentPadding)
}