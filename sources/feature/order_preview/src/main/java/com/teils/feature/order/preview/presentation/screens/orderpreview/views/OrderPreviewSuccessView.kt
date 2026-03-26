package com.teils.feature.order.preview.presentation.screens.orderpreview.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.animations.ProdUiLottieAnimation
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.preview.R

@Composable
internal fun OrderPreviewSuccessView(
    animationPlayed: Boolean,
    onAnimationFinish: () -> Unit,
) {
    Column(
        Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface.copy(0.7f))
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ProdUiLottieAnimation(
            rawRes = R.raw.lottie_success,
            isPlaying = !animationPlayed,
            tint = MaterialTheme.colorScheme.onSurface,
            onAnimationCompleted = onAnimationFinish,
            modifier = Modifier.size(100.dp),
        )

        Spacer(Modifier.height(12.dp))

        ProdUiText(
            text = stringResource(R.string.order_preview_screen_success_title),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.titleLarge,
        )
    }
}