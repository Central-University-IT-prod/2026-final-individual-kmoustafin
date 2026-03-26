package com.teils.feature.navigation.presentation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith

/** Анимации при навигации в корневом навигационном контейнере */
internal object BaseNavHostAnimations {
    private const val SLIDE_ANIMATION_DURATION = 300
    private const val FADE_ANIMATION_DURATION = 500

    /**
     * **Анимация появления нового экрана:**
     * - Предыдущий экран плавно скрывается
     * - Новый экран выезжает справа
     */
    val enterScreenAnimation =
        slideInHorizontally(
            initialOffsetX = { fullWidth -> fullWidth },
            animationSpec = tween(SLIDE_ANIMATION_DURATION)
        ) togetherWith fadeOut(
            tween(FADE_ANIMATION_DURATION)
        )

    /**
     * **Анимация выхода с экрана (жест/клик назад):**
     * - Текущий экран уезжает направо
     * - Предыдущий экран плавно появляется
     */
    val exitScreenAnimation =
        fadeIn(
            tween(FADE_ANIMATION_DURATION)
        ) togetherWith slideOutHorizontally(
            targetOffsetX = { fullWidth -> fullWidth },
            animationSpec = tween(SLIDE_ANIMATION_DURATION)
        )
}
