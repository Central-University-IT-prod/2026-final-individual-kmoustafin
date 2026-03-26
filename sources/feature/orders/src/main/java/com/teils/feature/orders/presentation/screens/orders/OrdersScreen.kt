package com.teils.feature.orders.presentation.screens.orders

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable

/**
 * # Экран Мои заявки
 *
 * Содержит список из созданных кредитных заявок.
 */
@Composable
fun OrdersScreen(
    navigateToOrderDetailsScreen: (orderId: Long) -> Unit,
    contentPadding: PaddingValues,
) {
    OrdersScreenView(navigateToOrderDetailsScreen, contentPadding)
}