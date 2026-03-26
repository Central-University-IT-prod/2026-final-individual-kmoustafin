package com.teils.feature.order.form.presentation.screens.orderform.ui.views

import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenViewModel
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState
import com.teils.feature.order.form.presentation.screens.orderform.ui.OrderFormScreenTabs
import com.teils.feature.order.form.presentation.screens.orderform.ui.tabs.OrderFormLoanInfoTab
import com.teils.feature.order.form.presentation.screens.orderform.ui.tabs.OrderFormPassportTab
import com.teils.feature.order.form.presentation.screens.orderform.ui.tabs.OrderFormPersonalInfoTab

@Composable
internal fun OrderFormPagerView(
    tabs: List<OrderFormScreenTabs>,
    pagerState: PagerState,
    state: OrderFormScreenState,
    viewModel: OrderFormScreenViewModel,
) {
    HorizontalPager(
        state = pagerState,
        verticalAlignment = Alignment.Top,
        beyondViewportPageCount = 2,
    ) {
        when (tabs[it]) {
            OrderFormScreenTabs.PASSPORT_INFO ->
                OrderFormPassportTab(state, viewModel::handle)

            OrderFormScreenTabs.PERSONAL_INFO ->
                OrderFormPersonalInfoTab(state, viewModel::handle)

            OrderFormScreenTabs.LOAN_INFO ->
                OrderFormLoanInfoTab(state, viewModel::handle)
        }
    }
}