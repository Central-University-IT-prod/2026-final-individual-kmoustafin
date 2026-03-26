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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.time.utils.localdatetime.toFormattedString
import com.teils.core.uikit.presentation.modifiers.shimmer
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.details.R

@Composable
internal fun OrderDetailsPrimaryInfoView(
    loan: LoanModel?,
    order: OrderModel?,
    scrollAnimationProgress: Float,
) {
    if (loan != null && order != null) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(32.dp))
                .alpha(1f - scrollAnimationProgress)
                .background(MaterialTheme.colorScheme.surface)
                .padding(24.dp)
        ) {
            ProdUiText(
                text = loan.name,
                style = MaterialTheme.typography.titleLarge,
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(
                    R.string.order_details_created_at_title,
                    order.createdAt.toFormattedString(),
                ),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    } else {
        Spacer(
            Modifier
                .fillMaxWidth()
                .height(112.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(32.dp))
                .shimmer()
        )
    }
}