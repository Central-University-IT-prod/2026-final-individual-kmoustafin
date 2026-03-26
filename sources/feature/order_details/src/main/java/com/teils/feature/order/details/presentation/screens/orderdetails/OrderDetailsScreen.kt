package com.teils.feature.order.details.presentation.screens.orderdetails

import androidx.compose.runtime.Composable

/**
 * # Экран Детали Заявки
 *
 * Содержит подробное описание кредитной заявки, добавленной пользователем.
 */
@Composable
fun OrderDetailsScreen(
    orderId: Long,
    navigateBack: () -> Unit,
) {
    OrderDetailsScreenView(orderId, navigateBack)
}