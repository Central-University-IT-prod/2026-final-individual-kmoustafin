package com.teils.feature.order.preview.presentation.screens.orderpreview

import androidx.compose.runtime.Composable

/**
 * # Экран предпросмотра заявки / успешного создания заявки
 *
 * Отображает виджет об успешном создании заявки, а также таблицу со всем ее содержанием.
 */
@Composable
fun OrderPreviewScreen(
    orderId: Long,
    navigateToOrdersScreen: () -> Unit,
) {
    OrderPreviewScreenView(orderId, navigateToOrdersScreen)
}