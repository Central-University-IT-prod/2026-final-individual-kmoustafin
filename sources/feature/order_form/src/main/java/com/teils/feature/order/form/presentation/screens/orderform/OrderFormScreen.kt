package com.teils.feature.order.form.presentation.screens.orderform

import androidx.compose.runtime.Composable
import com.teils.common.loans.utils.loan.LoanType
import com.teils.feature.order.form.presentation.screens.orderform.ui.OrderFormScreenView

/**
 * # Экран заполнения кредитной заявки
 *
 * Представляет собой pager с множеством полей, необходимых для создания заявки.
 */
@Composable
fun OrderFormScreen(
    loanType: LoanType,
    navigateBack: () -> Unit,
    navigateToOrderPreviewScreen: (orderId: Long) -> Unit,
) {
    OrderFormScreenView(loanType, navigateBack, navigateToOrderPreviewScreen)
}