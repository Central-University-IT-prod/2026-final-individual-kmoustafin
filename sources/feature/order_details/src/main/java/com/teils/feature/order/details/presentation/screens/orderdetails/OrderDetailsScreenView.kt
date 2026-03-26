package com.teils.feature.order.details.presentation.screens.orderdetails

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.orders.presentation.views.orderexportbottomsheet.OrderExportBottomSheet
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.uikit.presentation.utils.color.toColor
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.core.vibration.presentation.provider.LocalProdVibrator
import com.teils.feature.order.details.R
import com.teils.feature.order.details.presentation.screens.orderdetails.views.OrderDetailsAiWidgetView
import com.teils.feature.order.details.presentation.screens.orderdetails.views.OrderDetailsApprovalChanceView
import com.teils.feature.order.details.presentation.screens.orderdetails.views.OrderDetailsDeleteButtonView
import com.teils.feature.order.details.presentation.screens.orderdetails.views.OrderDetailsPrimaryInfoView
import com.teils.feature.order.details.presentation.screens.orderdetails.views.OrderDetailsToolbarView
import com.teils.feature.order.details.presentation.screens.orderdetails.views.table.OrderDetailsTableView
import kotlin.math.absoluteValue

private const val ANIMATION_FINISH_SCROLL_OFFSET = 400f

@Composable
internal fun OrderDetailsScreenView(
    orderId: Long,
    navigateBack: () -> Unit,
    viewModel: OrderDetailsScreenViewModel =
        hiltViewModel<OrderDetailsScreenViewModel, OrderDetailsScreenViewModel.Factory>(
            creationCallback = { it.create(orderId) },
        ),
) {
    val order by viewModel.order.collectAsStateWithLifecycle()
    val similarOrders by viewModel.similarOrders.collectAsStateWithLifecycle()
    val loanInfo by viewModel.loanInfo.collectAsStateWithLifecycle()
    val approvalChance by viewModel.approvalChance.collectAsStateWithLifecycle()
    val showExportBottomSheet by viewModel.showExportBottomSheet.collectAsStateWithLifecycle()

    val vibrator = LocalProdVibrator.current

    val lazyListState = rememberLazyListState()
    val scrollAnimationProgress by remember {
        derivedStateOf {
            lazyListState.layoutInfo.visibleItemsInfo.firstOrNull()
                ?.run { (index * size + offset.absoluteValue) / ANIMATION_FINISH_SCROLL_OFFSET }
                ?.coerceIn(0f, 1f) ?: 0f
        }
    }

    val primaryColor by animateColorAsState(
        targetValue = loanInfo?.colorHex?.toColor() ?: Color.Transparent,
        animationSpec = tween(600)
    )

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Image(
            painter = painterResource(R.drawable.order_details_background),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .height(300.dp)
                .fillMaxWidth()
                .alpha(1f - scrollAnimationProgress),
            contentScale = ContentScale.FillWidth,
            colorFilter = ColorFilter.tint(primaryColor)
        )

        OrderDetailsToolbarView(
            loan = loanInfo,
            order = order,
            primaryColor = primaryColor,
            scrollAnimationProgress = scrollAnimationProgress,
            showExportBottomSheet = viewModel::showExportBottomSheet,
            navigateBack = navigateBack,
        )

        LazyColumn(
            state = lazyListState,
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(top = 180.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            userScrollEnabled = order != null,
        ) {
            item { OrderDetailsPrimaryInfoView(loanInfo, order, scrollAnimationProgress) }

            if (order?.type != OrderType.CREDIT_CARD) {
                item { OrderDetailsApprovalChanceView(approvalChance) }

                item { OrderDetailsAiWidgetView(order) }
            }

            item { OrderDetailsTableView(order, similarOrders) }

            item {
                OrderDetailsDeleteButtonView(
                    onClick = {
                        vibrator.vibrate(ProdVibratorMode.MEDIUM_VIBRATION)
                        viewModel.deleteOrder().invokeOnCompletion { navigateBack() }
                    }
                )
            }
        }
    }

    order?.let { order ->
        OrderExportBottomSheet(
            order = order,
            shown = showExportBottomSheet,
            onDismiss = viewModel::hideExportBottomSheet,
        )
    }
}