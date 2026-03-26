package com.teils.core.vibration.presentation.provider

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.teils.core.vibration.presentation.ProdVibrator

/**
 * # ProdVibratorProvider
 *
 * Предоставляет доступ к [ProdVibrator] всем дочерним Composable-элементам через LocalProdVibrator.
 */
@Composable
fun ProdVibratorProvider(vibrator: ProdVibrator, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        value = LocalProdVibrator provides vibrator,
        content = content,
    )
}