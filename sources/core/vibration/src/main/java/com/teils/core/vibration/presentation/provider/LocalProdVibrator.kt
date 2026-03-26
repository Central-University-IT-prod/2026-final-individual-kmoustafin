package com.teils.core.vibration.presentation.provider

import androidx.compose.runtime.staticCompositionLocalOf
import com.teils.core.vibration.presentation.ProdVibrator

/**
 * # LocalProdVibrator
 *
 * Позволяет работать с вибрацией из Composable-функций.
 * Прокси для [com.teils.core.vibration.presentation.ProdVibrator].
 *
 * > ⚠️ Место использования должно быть обернуто в [ProdVibratorProvider] (см. MainActivity).
 */
val LocalProdVibrator = staticCompositionLocalOf<ProdVibrator> {
    error("No ProdVibrator provided")
}