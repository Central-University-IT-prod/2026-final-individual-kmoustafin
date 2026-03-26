package com.teils.common.orders.presentation.views.orderexportbottomsheet.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.orders.R
import com.teils.common.orders.presentation.views.orderexportbottomsheet.OrderExportBottomSheetViewModel
import com.teils.common.orders.utils.export.OrderExportFileType
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.uikit.presentation.text.ProdUiText

@Composable
internal fun OrderExportBottomSheetNotStartedView(
    order: OrderModel,
    viewModel: OrderExportBottomSheetViewModel
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp)
            .padding(bottom = 32.dp),
    ) {
        ProdUiText(
            text = stringResource(R.string.order_export_bottom_sheet_file_type_selector_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(Modifier.height(32.dp))

        OrderExportFileTypeOptionView(
            text = stringResource(R.string.order_export_bottom_sheet_file_type_selector_json),
            onClick = { viewModel.downloadOrderFile(order, OrderExportFileType.JSON) }
        )

        Spacer(Modifier.height(16.dp))

        OrderExportFileTypeOptionView(
            text = stringResource(R.string.order_export_bottom_sheet_file_type_selector_csv),
            onClick = { viewModel.downloadOrderFile(order, OrderExportFileType.CSV) }
        )
    }
}

@Composable
private fun OrderExportFileTypeOptionView(text: String, onClick: () -> Unit) {
    ProdUiText(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .clickable(onClick = onClick)
            .padding(16.dp),
    )
}