package com.teils.feature.orders.presentation.screens.orders.views

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.core.vibration.presentation.provider.LocalProdVibrator
import com.teils.feature.orders.R

@Composable
internal fun OrdersFiltersView(
    sortFromNewest: Boolean,
    selectedOrderTypeFilters: Set<OrderType>,
    toggleSortMode: () -> Unit,
    toggleFilter: (OrderType) -> Unit,
) {
    val vibrator = LocalProdVibrator.current

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .statusBarsPadding()
            .padding(top = 16.dp),
    ) {
        item {
            Icon(
                painter = painterResource(
                    if (sortFromNewest) R.drawable.sort_from_top
                    else R.drawable.sort_from_bottom
                ),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onSurface)
                    .clickable {
                        vibrator.vibrate(ProdVibratorMode.HEAVY_CLICK)
                        toggleSortMode()
                    }
                    .padding(8.dp),
            )
        }

        items(
            items = OrderType.entries.sortedBy { it !in selectedOrderTypeFilters },
            key = { it.name },
        ) {
            FilterChipView(
                orderType = it,
                selected = it in selectedOrderTypeFilters,
                onClick = {
                    vibrator.vibrate(ProdVibratorMode.LIGHT_CLICK)
                    toggleFilter(it)
                },
            )
        }
    }
}

@Composable
private fun LazyItemScope.FilterChipView(
    orderType: OrderType,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.onSurface
        else MaterialTheme.colorScheme.surface
    )

    val textColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.surface
        else MaterialTheme.colorScheme.onSurface
    )

    Row(
        modifier = Modifier
            .animateItem()
            .animateContentSize()
            .height(36.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ProdUiText(
            text = orderType.getFilterTitle(),
            style = MaterialTheme.typography.bodySmall,
            color = textColor,
        )

        if (selected) {
            Spacer(Modifier.width(8.dp))

            Icon(
                painter = painterResource(R.drawable.cross),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun OrderType.getFilterTitle() = stringResource(
    when (this) {
        OrderType.CONSUMER_LOAN -> R.string.orders_screen_consumer_loan_filter
        OrderType.MORTGAGE_LOAN -> R.string.orders_screen_mortgage_loan_filter
        OrderType.CAR_LOAN -> R.string.orders_screen_car_loan_filter
        OrderType.CREDIT_CARD -> R.string.orders_screen_credit_card_filter
        OrderType.LEASING -> R.string.orders_screen_leasing_filter
    }
)