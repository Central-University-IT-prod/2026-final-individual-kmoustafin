package com.teils.feature.orders.presentation.screens.orders

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.orders.presentation.views.orderexportbottomsheet.OrderExportBottomSheet
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.orders.R
import com.teils.feature.orders.presentation.screens.orders.views.OrdersFiltersView
import com.teils.feature.orders.presentation.screens.orders.views.OrdersImportError
import com.teils.feature.orders.presentation.screens.orders.views.list.OrdersListItem

private const val ORDER_INPUT_MIME_TYPES = "*/*"

@Composable
internal fun OrdersScreenView(
    navigateToOrderDetailsScreen: (orderId: Long) -> Unit,
    contentPadding: PaddingValues,
    viewModel: OrdersScreenViewModel = hiltViewModel(),
) {
    val sortFromNewest by viewModel.sortFromNewest.collectAsStateWithLifecycle()
    val selectedOrderTypeFilters by viewModel.selectedOrderTypeFilters.collectAsStateWithLifecycle()
    val showOrderImportError by viewModel.showOrderImportError.collectAsStateWithLifecycle()
    val orderImportError by viewModel.orderImportError.collectAsStateWithLifecycle()
    val orders by viewModel.orders.collectAsStateWithLifecycle()
    val showExportBottomSheet by viewModel.showExportBottomSheet.collectAsStateWithLifecycle()
    val orderToExport by viewModel.orderToExport.collectAsStateWithLifecycle()

    val importFileLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { it?.let { viewModel.importOrder(it) } },
    )

    LaunchedEffect(Unit) {
        viewModel.loadOrders()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            userScrollEnabled = orders?.isNotEmpty() == true,
        ) {
            item {
                OrdersFiltersView(
                    sortFromNewest,
                    selectedOrderTypeFilters,
                    viewModel::toggleSortMode,
                    viewModel::toggleFilter,
                )

                OrdersImportError(
                    showOrderImportError,
                    orderImportError,
                    viewModel::hideImportError
                )
            }

            orders?.let { orders ->
                items(items = orders, key = { it.id }) {
                    OrdersListItem(
                        order = it,
                        onClick = { navigateToOrderDetailsScreen(it.id) },
                        onExportClick = { viewModel.exportOrder(it) },
                        onDeleteClick = { viewModel.deleteOrder(it.id) },
                    )
                }
            }

            item { Spacer(Modifier.height(contentPadding.calculateBottomPadding() + 72.dp)) }
        }

        if (orders?.isEmpty() == true) {
            ProdUiText(
                text = stringResource(R.string.orders_screen_no_orders),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.Center),
            )
        }

        FloatingActionButton(
            onClick = { importFileLauncher.launch(ORDER_INPUT_MIME_TYPES) },
            containerColor = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = contentPadding.calculateBottomPadding() + 16.dp, end = 16.dp),
        ) {
            Icon(
                painter = painterResource(R.drawable.plus),
                contentDescription = null,
                modifier = Modifier.size(28.dp),
                tint = MaterialTheme.colorScheme.background,
            )
        }
    }

    orderToExport?.let { order ->
        OrderExportBottomSheet(
            order = order,
            shown = showExportBottomSheet,
            onDismiss = viewModel::hideExportBottomSheet,
        )
    }
}