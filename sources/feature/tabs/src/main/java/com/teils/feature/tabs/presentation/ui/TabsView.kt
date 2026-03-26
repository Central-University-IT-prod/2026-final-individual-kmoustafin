package com.teils.feature.tabs.presentation.ui

import androidx.annotation.RawRes
import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.teils.core.uikit.presentation.animations.ProdUiLottieAnimation
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.tabs.R
import com.teils.feature.tabs.presentation.navigation.TabsContainerScreen

@Composable
internal fun TabsView(
    selectedTab: TabsContainerScreen?,
    onTabChanged: (TabsContainerScreen) -> Unit,
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface.copy(0.98f),
        windowInsets = WindowInsets(),
        modifier = Modifier
            .height(IntrinsicSize.Min)
            .shadow(
                elevation = 4.dp,
                shape = RectangleShape,
                clip = false,
                ambientColor = MaterialTheme.colorScheme.onBackground
            )
    ) {
        Tab.entries.forEach { tab ->
            tab.toTabsContainerScreen().let { tabsContainerScreen ->
                TabView(
                    tab = tab,
                    selected = selectedTab == tabsContainerScreen,
                    onClick = { onTabChanged(tabsContainerScreen) },
                )
            }
        }
    }
}

@Composable
private fun RowScope.TabView(tab: Tab, selected: Boolean, onClick: () -> Unit) {
    var animating by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                enabled = !selected,
                onClick = {
                    animating = true
                    onClick()
                },
            )
            .navigationBarsPadding()
            .padding(top = 12.dp, bottom = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        ProdUiLottieAnimation(
            rawRes = tab.iconRes,
            isPlaying = animating,
            onAnimationCompleted = { animating = false },
            tint = if (selected) MaterialTheme.colorScheme.onSurface
            else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(26.dp)
        )

        Spacer(Modifier.height(2.dp))

        ProdUiText(
            text = stringResource(tab.nameRes),
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.sp),
            color = if (selected) MaterialTheme.colorScheme.onSurface
            else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// Элементы, отображаемые в нижней панели навигации
private enum class Tab(
    @get:RawRes val iconRes: Int,
    @get:StringRes val nameRes: Int,
) {
    LOANS(R.raw.lottie_wallet, R.string.loans_tab_name),
    ANALYTICS(R.raw.lottie_chart, R.string.analytics_tab_name),
    ORDERS(R.raw.lottie_clock, R.string.orders_tab_name),
}

private fun Tab.toTabsContainerScreen(): TabsContainerScreen = when (this) {
    Tab.LOANS -> TabsContainerScreen.LoansScreen
    Tab.ANALYTICS -> TabsContainerScreen.AnalyticsScreen
    Tab.ORDERS -> TabsContainerScreen.OrdersScreen
}