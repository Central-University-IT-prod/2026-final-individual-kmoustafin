package com.teils.feature.tabs.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.rememberNavBackStack
import com.teils.common.loans.utils.loan.LoanType
import com.teils.feature.tabs.presentation.navigation.TabsContainerScreen
import com.teils.feature.tabs.presentation.navigation.TabsNavHost
import com.teils.feature.tabs.presentation.ui.TabsView


/**
 * # TabsContainer
 *
 * Контейнер с таб-баром (нижняя панель навигации).
 */
@Composable
fun TabsContainer(
    navigateToLoanDetailsScreen: (LoanType) -> Unit,
    navigateToOrderDetailsScreen: (orderId: Long) -> Unit,
) {
    val backStack = rememberNavBackStack(TabsContainerScreen.LoansScreen)

    Scaffold(
        bottomBar = {
            TabsView(
                selectedTab = (backStack.last() as? TabsContainerScreen),
                onTabChanged = backStack::add
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { contentPadding ->
        TabsNavHost(
            backStack,
            contentPadding,
            navigateToLoanDetailsScreen,
            navigateToOrderDetailsScreen,
        )
    }
}