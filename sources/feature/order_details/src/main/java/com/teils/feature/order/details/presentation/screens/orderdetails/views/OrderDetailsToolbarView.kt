package com.teils.feature.order.details.presentation.screens.orderdetails.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.time.utils.localdatetime.toFormattedString
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.details.R

@Composable
internal fun BoxScope.OrderDetailsToolbarView(
    loan: LoanModel?,
    order: OrderModel?,
    primaryColor: Color,
    scrollAnimationProgress: Float,
    showExportBottomSheet: () -> Unit,
    navigateBack: () -> Unit,
) {
    Box(
        modifier = Modifier
            .align(Alignment.TopCenter)
            .fillMaxWidth()
            .zIndex(1f)
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(MaterialTheme.colorScheme.surface.copy(scrollAnimationProgress))
            .background(primaryColor.copy(scrollAnimationProgress * 0.3f))
            .statusBarsPadding()
            .height(80.dp)
            .padding(16.dp),
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow_left),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = navigateBack
                )
                .size(32.dp),
            tint = MaterialTheme.colorScheme.onBackground,
        )

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .alpha(scrollAnimationProgress)
                .padding(horizontal = 52.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            loan?.let {
                ProdUiText(
                    text = loan.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                )
            }

            Spacer(Modifier.height(2.dp))

            order?.let {
                ProdUiText(
                    text = stringResource(
                        R.string.order_details_created_at_title,
                        order.createdAt.toFormattedString(),
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                )
            }
        }

        Icon(
            painter = painterResource(R.drawable.download),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .clip(CircleShape)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = showExportBottomSheet,
                    enabled = order != null
                )
                .size(32.dp),
            tint = MaterialTheme.colorScheme.onBackground.copy(if (order == null) 0.2f else 1f),
        )
    }
}