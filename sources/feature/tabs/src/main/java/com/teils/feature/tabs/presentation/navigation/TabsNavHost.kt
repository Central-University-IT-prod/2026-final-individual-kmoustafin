package com.teils.feature.tabs.presentation.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.teils.common.loans.utils.loan.LoanType
import com.teils.feature.analytics.presentation.screens.analytics.AnalyticsScreen
import com.teils.feature.loans.presentation.screens.loans.LoansScreen
import com.teils.feature.orders.presentation.screens.orders.OrdersScreen

/**
 * # TabsNavHost
 *
 * Граф навигации главного меню. Отвечает за перемещение между экранами внутри таб-бара(нижняя панель навигации).
 *
 * [Полная схема навигации](https://unidraw.io/app/board/dd07890fcc922718a51f?elementId=ahRG95V7t6dwxsHm7almd)
 */
@Composable
internal fun TabsNavHost(
    navigationStack: NavBackStack<NavKey>,
    contentPadding: PaddingValues,
    navigateToLoanDetailsScreen: (LoanType) -> Unit,
    navigateToOrderDetailsScreen: (orderId: Long) -> Unit,
) {
    NavDisplay(
        backStack = navigationStack,
        modifier = Modifier
            .fillMaxSize()
            .padding(),
        entryProvider = entryProvider {
            entry<TabsContainerScreen.LoansScreen> {
                LoansScreen(navigateToLoanDetailsScreen, contentPadding)
            }

            entry<TabsContainerScreen.AnalyticsScreen> {
                AnalyticsScreen(contentPadding)
            }

            entry<TabsContainerScreen.OrdersScreen> {
                OrdersScreen(navigateToOrderDetailsScreen, contentPadding)
            }
        },
        transitionSpec = { TabsNavHostAnimations.defaultAnimation },
        popTransitionSpec = { TabsNavHostAnimations.defaultAnimation },
        predictivePopTransitionSpec = { TabsNavHostAnimations.defaultAnimation },
    )
}