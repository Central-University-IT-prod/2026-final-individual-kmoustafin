package com.teils.feature.analytics.presentation.screens.analytics.views

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.teils.common.ai.presentation.views.aiwidget.AiWidget
import com.teils.common.ai.utils.aiwidget.AiWidgetMode
import com.teils.core.uikit.presentation.modifiers.shimmer

@Composable
internal fun AnalyticsAiAnalysisView(keyRate: Float?) {
    keyRate?.let { keyRate ->
        AiWidget(
            mode = AiWidgetMode.KeyRateAnalysis(keyRate),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
    } ?: Spacer(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(64.dp)
            .clip(CircleShape)
            .shimmer()
    )
}