package com.teils.feature.order.details.presentation.screens.orderdetails.views.table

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
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.table.presentation.views.table.TableView
import com.teils.core.uikit.presentation.modifiers.shimmer
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.details.R

private const val DEFAULT_TABLE_COLUMN_COUNT = 2
private const val TABLE_EMPTY_CELL_CONTENT = ""

@Composable
internal fun OrderDetailsTableView(
    order: OrderModel?,
    similarOrders: List<OrderModel>,
) {
    ProdUiText(
        text = stringResource(R.string.order_details_screen_your_order),
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier
            .padding(top = 16.dp)
            .padding(horizontal = 16.dp),
    )

    Spacer(Modifier.height(16.dp))

    order?.let {
        TableView(
            rows = configureTableRows(order, similarOrders),
            columnCount = DEFAULT_TABLE_COLUMN_COUNT + similarOrders.size,
            cell = @Composable {
                ProdUiText(
                    text = it ?: TABLE_EMPTY_CELL_CONTENT,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodySmall,
                )
            },
        )
    } ?: Spacer(
        Modifier
            .padding(horizontal = 8.dp)
            .fillMaxWidth()
            .height(700.dp)
            .clip(RoundedCornerShape(8.dp))
            .shimmer()
    )
}