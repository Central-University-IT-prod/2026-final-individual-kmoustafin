package com.teils.feature.loan.details.presentation.screens.loandetails

import androidx.compose.runtime.Composable
import com.teils.common.loans.utils.loan.LoanType

/**
 * # Экран Детали Кредита
 *
 * Содержит подробное описание предложенного займа.
 */
@Composable
fun LoanDetailsScreen(
    loanType: LoanType,
    navigateToOrderFormScreen: (LoanType) -> Unit,
    navigateBack: () -> Unit,
) {
    LoanDetailsScreenView(
        loanType = loanType,
        navigateToOrderFormScreen = navigateToOrderFormScreen,
        navigateBack = navigateBack
    )
}