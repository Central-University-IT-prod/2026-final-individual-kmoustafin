package com.teils.feature.analytics.presentation.screens.analytics.views

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.modifiers.shimmer

internal fun LazyListScope.analyticsScreenShimmerView() {
    item {
        Spacer(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(120.dp)
                .clip(RoundedCornerShape(32.dp))
                .shimmer()
        )
    }

    item {
        Spacer(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(440.dp)
                .clip(RoundedCornerShape(32.dp))
                .shimmer()
        )
    }

    item {
        Spacer(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(80.dp)
                .clip(RoundedCornerShape(32.dp))
                .shimmer()
        )
    }
}