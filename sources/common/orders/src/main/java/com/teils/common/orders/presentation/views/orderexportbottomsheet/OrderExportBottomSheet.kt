package com.teils.common.orders.presentation.views.orderexportbottomsheet

import androidx.compose.runtime.Composable
import com.teils.common.orders.utils.order.OrderModel

@Composable
fun OrderExportBottomSheet(
    order: OrderModel,
    shown: Boolean,
    onDismiss: () -> Unit,
) {
    OrderExportBottomSheetView(order, shown, onDismiss)
}