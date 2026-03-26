package com.teils.feature.analytics.presentation.screens.analytics.views

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.teils.common.sdui.SDUIComponentsLibrary
import com.teils.common.sdui.presentation.SDUIComponent
import com.teils.core.uikit.presentation.modifiers.shimmer

@Composable
internal fun AnalyticsInfoCardView() {
    SDUIComponent(
        componentId = SDUIComponentsLibrary.ANALYTICS_INFO_CARD,
        shimmer = {
            Spacer(
                Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .shimmer(),
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 300.dp)
            .padding(horizontal = 16.dp),
    )
}