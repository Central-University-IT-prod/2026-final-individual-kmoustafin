package com.teils.feature.navigation.presentation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.teils.feature.loan.details.presentation.screens.loandetails.LoanDetailsScreen
import com.teils.feature.order.details.presentation.screens.orderdetails.OrderDetailsScreen
import com.teils.feature.order.form.presentation.screens.orderform.OrderFormScreen
import com.teils.feature.order.preview.presentation.screens.orderpreview.OrderPreviewScreen
import com.teils.feature.tabs.presentation.TabsContainer

/**
 * # BaseNavHost
 *
 * Корень графа навигации. Отвечает за перемещение между экранами вне таб-бара (нижняя панель навигации).
 *
 * [Полная схема навигации](https://unidraw.io/app/board/dd07890fcc922718a51f?elementId=ahRG95V7t6dwxsHm7almd)
 */
@Composable
fun BaseNavHost() {
    val backStack = rememberNavBackStack(BaseScreen.TabsContainer)

    val safeNavigateBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<BaseScreen.TabsContainer> {
                TabsContainer(
                    navigateToLoanDetailsScreen = { loanType ->
                        backStack.add(BaseScreen.LoanDetailsScreen(loanType))
                    },
                    navigateToOrderDetailsScreen = { orderId ->
                        backStack.add(BaseScreen.OrderDetailsScreen(orderId))
                    }
                )
            }

            entry<BaseScreen.LoanDetailsScreen> {
                LoanDetailsScreen(
                    loanType = it.loanType,
                    navigateToOrderFormScreen = { loanType ->
                        backStack.add(BaseScreen.OrderFormScreen(loanType))
                    },
                    navigateBack = safeNavigateBack,
                )
            }

            entry<BaseScreen.OrderFormScreen> {
                OrderFormScreen(
                    loanType = it.loanType,
                    navigateBack = safeNavigateBack,
                    navigateToOrderPreviewScreen = { orderId ->
                        backStack.add(BaseScreen.OrderPreviewScreen(orderId))
                    }
                )
            }

            entry<BaseScreen.OrderPreviewScreen> {
                OrderPreviewScreen(
                    orderId = it.orderId,
                    navigateToOrdersScreen = {
                        while (backStack.lastOrNull() !is BaseScreen.TabsContainer) {
                            safeNavigateBack()
                        }
                    }
                )
            }

            entry<BaseScreen.OrderDetailsScreen> {
                OrderDetailsScreen(
                    orderId = it.orderId,
                    navigateBack = safeNavigateBack,
                )
            }
        },
        transitionSpec = { BaseNavHostAnimations.enterScreenAnimation },
        popTransitionSpec = { BaseNavHostAnimations.exitScreenAnimation },
        predictivePopTransitionSpec = { BaseNavHostAnimations.exitScreenAnimation },
        modifier = Modifier.windowInsetsPadding(
            WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal)
        ),
    )
}