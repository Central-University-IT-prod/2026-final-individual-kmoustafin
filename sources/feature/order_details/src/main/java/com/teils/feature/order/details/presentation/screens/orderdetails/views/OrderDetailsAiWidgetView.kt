package com.teils.feature.order.details.presentation.screens.orderdetails.views

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.teils.common.ai.presentation.views.aiwidget.AiWidget
import com.teils.common.ai.utils.aiwidget.AiWidgetMode
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.money.utils.money.toFormattedString
import com.teils.core.uikit.presentation.modifiers.shimmer

@Composable
internal fun OrderDetailsAiWidgetView(order: OrderModel?) {
    order?.let {
        AiWidget(
            AiWidgetMode.LoanOrderAnalysis(
                employer = order.employerName,
                monthlyIncome = order.monthlyIncome.toFormattedString(),
                loanAmount = order.loanAmount?.toFormattedString(),
                loanTermYears = order.loanDurationYears,
                loanPurpose = order.objectToBuy
                    ?: order.vehicleToBuy
                    ?: order.leasingGoal
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
        )
    } ?: Spacer(
        Modifier
            .fillMaxWidth()
            .height(96.dp)
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(32.dp))
            .shimmer()
    )
}