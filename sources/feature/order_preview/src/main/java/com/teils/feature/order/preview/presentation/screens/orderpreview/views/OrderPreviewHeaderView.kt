package com.teils.feature.order.preview.presentation.screens.orderpreview.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.preview.R

@Composable
internal fun OrderPreviewHeaderView(
    loanInfo: LoanModel?,
    order: OrderModel?,
    showExportBottomSheet: () -> Unit,
) {
    Row(
        Modifier
            .statusBarsPadding()
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        loanInfo?.let {
            ProdUiText(
                text = loanInfo.name,
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(Modifier.width(16.dp))

        Icon(
            painter = painterResource(R.drawable.download),
            contentDescription = null,
            modifier = Modifier
                .clip(CircleShape)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = showExportBottomSheet,
                    enabled = order != null,
                )
                .size(32.dp),
            tint = MaterialTheme.colorScheme.onBackground.copy(if (order == null) 0.2f else 1f),
        )
    }
}