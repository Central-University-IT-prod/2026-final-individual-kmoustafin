package com.teils.feature.orders.presentation.screens.orders.views.list

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.time.utils.localdatetime.toFormattedString
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.orders.R

private const val NEW_ORDER_BADGE_ANIMATION_DURATION = 200

@Composable
internal fun LazyItemScope.OrdersListItem(
    order: OrderModel,
    onClick: () -> Unit,
    onExportClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .animateItem()
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(32.dp))
            .clickable(onClick = onClick)
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(Modifier.weight(1f)) {
            AnimatedVisibility(
                visible = order.isNew,
                enter = expandVertically(tween(NEW_ORDER_BADGE_ANIMATION_DURATION)) + fadeIn(
                    tween(
                        durationMillis = NEW_ORDER_BADGE_ANIMATION_DURATION,
                        delayMillis = NEW_ORDER_BADGE_ANIMATION_DURATION
                    )
                ),
                exit = fadeOut(tween(NEW_ORDER_BADGE_ANIMATION_DURATION)) + shrinkVertically(
                    animationSpec = tween(
                        durationMillis = NEW_ORDER_BADGE_ANIMATION_DURATION,
                        delayMillis = NEW_ORDER_BADGE_ANIMATION_DURATION
                    )
                )
            ) {
                Column {
                    ProdUiText(
                        text = stringResource(R.string.orders_screen_new_order),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                            .padding(horizontal = 12.dp, vertical = 2.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                    )

                    Spacer(Modifier.height(12.dp))
                }
            }

            ProdUiText(
                text = order.type.getTitle(),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(
                    R.string.orders_screen_order_creation_date,
                    order.createdAt.toFormattedString()
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }

        Spacer(Modifier.width(16.dp))

        OrdersListItemMenu(onExportClick, onDeleteClick)
    }
}

@Composable
private fun OrderType.getTitle() = stringResource(
    when (this) {
        OrderType.CONSUMER_LOAN -> R.string.orders_screen_consumer_loan_order
        OrderType.MORTGAGE_LOAN -> R.string.orders_screen_mortgage_loan_order
        OrderType.CAR_LOAN -> R.string.orders_screen_car_loan_order
        OrderType.CREDIT_CARD -> R.string.orders_screen_credit_card_order
        OrderType.LEASING -> R.string.orders_screen_leasing_order
    }
)