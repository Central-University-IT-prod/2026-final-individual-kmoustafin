package com.teils.feature.tabs.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith

/** Анимации при навигации в навигационном контейнере с таб-баром */
internal object TabsNavHostAnimations {
    private const val FADE_ANIMATION_DURATION = 200

    /**
     * **Анимация появления нового экрана:**
     * - Предыдущий экран плавно скрывается
     * - Новый экран плавно появляется справа
     */
    val defaultAnimation =
        fadeIn(tween(FADE_ANIMATION_DURATION)) togetherWith fadeOut(tween(FADE_ANIMATION_DURATION))

}