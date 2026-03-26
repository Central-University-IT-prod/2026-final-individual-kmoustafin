package com.teils.core.uikit.presentation.modifiers

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed

/**
 * # ProdUi: Modifier.shimmer
 *
 * Расширение Jetpack Compose Modifier, реализующее анимацию шиммера в стиле ProdUi на компоненте.
 * Анимация представляет собой плавное мерцание.
 */
fun Modifier.shimmer(): Modifier = composed {
    val infiniteTransition = rememberInfiniteTransition(label = "simple_shimmer")

    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.1f,
        targetValue = 0.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 500),
            repeatMode = RepeatMode.Reverse
        ),
    )

    this.background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = alpha))
}