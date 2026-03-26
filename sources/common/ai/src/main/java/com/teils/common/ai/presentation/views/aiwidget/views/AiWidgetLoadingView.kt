package com.teils.common.ai.presentation.views.aiwidget.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.modifiers.shimmer

@Composable
internal fun AiWidgetLoadingView() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
    ) {
        Spacer(
            Modifier
                .width(200.dp)
                .height(32.dp)
                .clip(CircleShape)
                .shimmer()
        )

        Spacer(Modifier.height(16.dp))


        Spacer(
            Modifier
                .fillMaxWidth()
                .height(24.dp)
                .clip(CircleShape)
                .shimmer()
        )

        Spacer(Modifier.height(8.dp))

        Spacer(
            Modifier
                .fillMaxWidth()
                .height(24.dp)
                .clip(CircleShape)
                .shimmer()
        )

        Spacer(Modifier.height(8.dp))

        Spacer(
            Modifier
                .width(100.dp)
                .height(24.dp)
                .clip(CircleShape)
                .shimmer()
        )
    }
}