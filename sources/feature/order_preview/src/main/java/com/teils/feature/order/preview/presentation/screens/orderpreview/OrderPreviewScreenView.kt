package com.teils.feature.order.preview.presentation.screens.orderpreview

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.orders.presentation.views.orderexportbottomsheet.OrderExportBottomSheet
import com.teils.core.uikit.presentation.buttons.ProdUiButton
import com.teils.core.uikit.presentation.utils.color.toColor
import com.teils.feature.order.preview.R
import com.teils.feature.order.preview.presentation.screens.orderpreview.views.OrderPreviewHeaderView
import com.teils.feature.order.preview.presentation.screens.orderpreview.views.OrderPreviewSuccessView
import com.teils.feature.order.preview.presentation.screens.orderpreview.views.table.OrderPreviewTableView

@Composable
internal fun OrderPreviewScreenView(
    orderId: Long,
    navigateToOrdersScreen: () -> Unit,
    viewModel: OrderPreviewScreenViewModel =
        hiltViewModel<OrderPreviewScreenViewModel, OrderPreviewScreenViewModel.Factory>(
            creationCallback = { it.create(orderId) },
        ),
) {
    val loanInfo by viewModel.loanInfo.collectAsStateWithLifecycle()
    val order by viewModel.order.collectAsStateWithLifecycle()
    val showExportBottomSheet by viewModel.showExportBottomSheet.collectAsStateWithLifecycle()

    val successAnimationPlayed = remember { mutableStateOf(false) }
    val animatedBackgroundImageColor by animateColorAsState(
        targetValue = loanInfo?.colorHex?.toColor() ?: Color.Transparent,
        animationSpec = tween(1000),
    )

    BackHandler {}

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Image(
            painter = painterResource(R.drawable.order_preview_background),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .height(300.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.FillWidth,
            colorFilter = ColorFilter.tint(animatedBackgroundImageColor),
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(32.dp)) {
            item { OrderPreviewHeaderView(loanInfo, order, viewModel::showExportBottomSheet) }

            item {
                OrderPreviewSuccessView(
                    animationPlayed = successAnimationPlayed.value,
                    onAnimationFinish = { successAnimationPlayed.value = true }
                )
            }

            item { OrderPreviewTableView(order) }

            item {
                Spacer(
                    Modifier
                        .navigationBarsPadding()
                        .height(88.dp)
                )
            }
        }

        Spacer(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(76.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, MaterialTheme.colorScheme.background)
                    )
                )
        )

        ProdUiButton(
            text = stringResource(R.string.order_preview_screen_to_orders_screen),
            onClick = navigateToOrdersScreen,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(16.dp)
                .fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.onBackground,
            contentColor = MaterialTheme.colorScheme.background,
        )
    }

    order?.let { order ->
        OrderExportBottomSheet(
            order = order,
            shown = showExportBottomSheet,
            onDismiss = viewModel::hideExportBottomSheet,
        )
    }
}