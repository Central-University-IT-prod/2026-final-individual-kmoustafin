package com.teils.feature.tabs.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * # TabsContainerScreen
 *
 * Компонент экрана внутри контейнера с таб-баром (TabsNavHost)
 *
 * См. [Полная схема навигации](https://unidraw.io/app/board/dd07890fcc922718a51f?elementId=ahRG95V7t6dwxsHm7almd)
 */
@Serializable
sealed interface TabsContainerScreen : NavKey {
    @Serializable
    data object LoansScreen : TabsContainerScreen

    @Serializable
    data object AnalyticsScreen : TabsContainerScreen

    @Serializable
    data object OrdersScreen : TabsContainerScreen
}