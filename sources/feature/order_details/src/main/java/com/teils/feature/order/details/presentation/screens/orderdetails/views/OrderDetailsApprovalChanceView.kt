package com.teils.feature.order.details.presentation.screens.orderdetails.views

import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.orders.domain.approvalchance.OrderApprovalChance
import com.teils.core.uikit.presentation.modifiers.shimmer
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.details.R

@Composable
internal fun OrderDetailsApprovalChanceView(approvalChance: OrderApprovalChance?) {
    approvalChance?.let {
        val (colorRes, textRes) = when (approvalChance) {
            OrderApprovalChance.LOW ->
                R.color.order_approval_chance_red to R.string.order_details_approval_chance_low

            OrderApprovalChance.MEDIUM ->
                R.color.order_approval_chance_yellow to
                        R.string.order_details_approval_chance_medium

            OrderApprovalChance.HIGH ->
                R.color.order_approval_chance_green to R.string.order_details_approval_chance_high
        }

        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(MaterialTheme.colorScheme.surface)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.Transparent, colorResource(colorRes).copy(0.2f))
                    )
                )
                .padding(24.dp)
        ) {
            ProdUiText(
                text = stringResource(textRes),
                style = MaterialTheme.typography.titleLarge,
                color = colorResource(colorRes),
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(R.string.order_details_approval_chance_title),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    } ?: Spacer(
        Modifier
            .fillMaxWidth()
            .height(112.dp)
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(32.dp))
            .shimmer()
    )
}