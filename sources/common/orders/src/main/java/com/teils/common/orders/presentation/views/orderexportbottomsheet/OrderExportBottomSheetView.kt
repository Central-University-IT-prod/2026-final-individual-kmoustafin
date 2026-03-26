package com.teils.common.orders.presentation.views.orderexportbottomsheet

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.orders.presentation.views.orderexportbottomsheet.views.OrderExportBottomSheetErrorView
import com.teils.common.orders.presentation.views.orderexportbottomsheet.views.OrderExportBottomSheetNotStartedView
import com.teils.common.orders.presentation.views.orderexportbottomsheet.views.OrderExportBottomSheetSuccessView
import com.teils.common.orders.utils.export.OrderExportStatus
import com.teils.common.orders.utils.order.OrderModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun OrderExportBottomSheetView(
    order: OrderModel,
    shown: Boolean,
    onDismiss: () -> Unit,
    viewModel: OrderExportBottomSheetViewModel = hiltViewModel()
) {
    val orderExportStatus by viewModel.orderExportStatus.collectAsStateWithLifecycle()

    if (shown) {
        ModalBottomSheet(
            onDismissRequest = {
                onDismiss()
                viewModel.resetExportStatus()
            },
            containerColor = MaterialTheme.colorScheme.surface,
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .animateContentSize()
            ) {
                when (orderExportStatus) {
                    OrderExportStatus.NotCompleted ->
                        OrderExportBottomSheetNotStartedView(order, viewModel)

                    OrderExportStatus.Error -> OrderExportBottomSheetErrorView()

                    is OrderExportStatus.Success -> OrderExportBottomSheetSuccessView()
                }
            }
        }
    }
}