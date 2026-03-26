package com.teils.feature.order.form.presentation.screens.orderform.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.loans.utils.loan.LoanType
import com.teils.core.uikit.presentation.utils.color.toColor
import com.teils.feature.order.form.R
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenCommand
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenViewModel
import com.teils.feature.order.form.presentation.screens.orderform.ui.views.OrderFormHeaderView
import com.teils.feature.order.form.presentation.screens.orderform.ui.views.OrderFormPageSelectorView
import com.teils.feature.order.form.presentation.screens.orderform.ui.views.OrderFormPagerView
import kotlinx.coroutines.launch
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenEffect as Effect

@Composable
internal fun OrderFormScreenView(
    loanType: LoanType,
    navigateBack: () -> Unit,
    navigateToOrderPreviewScreen: (orderId: Long) -> Unit,
    viewModel: OrderFormScreenViewModel =
        hiltViewModel<OrderFormScreenViewModel, OrderFormScreenViewModel.Factory>(
            creationCallback = { it.create(loanType) },
        ),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    /* На версиях Android < 9(API 28) не удается очищать фокус через LocalFocusManger.
    В качестве фикса используется FocusRequester, примененный к корневому элементу экрана.
    Похожая ошибка в IssueTraker https://issuetracker.google.com/issues/374031296 */
    val focusRequester = remember { FocusRequester() }

    val tabs = remember { getTabsByLoanType(loanType) }

    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberScrollState()
    val pagerState = rememberPagerState { tabs.size }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is Effect.NavigateBack -> navigateBack()
                is Effect.NavigateToOrderPreviewScreen ->
                    navigateToOrderPreviewScreen(effect.orderId)
            }
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        focusRequester.requestFocus()
    }

    Box(
        Modifier
            .fillMaxSize()
            .focusRequester(focusRequester)
            .focusable()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = focusRequester::requestFocus,
            )
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState),
    ) {
        Image(
            painter = painterResource(R.drawable.order_form_background),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .height(300.dp)
                .fillMaxWidth()
                .zIndex(-1f),
            contentScale = ContentScale.FillHeight,
            colorFilter = ColorFilter.tint(state.loan?.colorHex?.toColor() ?: Color.Transparent)
        )

        Column {
            Spacer(
                Modifier
                    .statusBarsPadding()
                    .height(16.dp)
            )

            OrderFormHeaderView(
                state = state,
                navigateBack = { viewModel.handle(OrderFormScreenCommand.BackButtonClick) },
                continueButtonClick = { viewModel.handle(OrderFormScreenCommand.ContinueButtonClick) }
            )

            Spacer(Modifier.height(32.dp))

            OrderFormPageSelectorView(
                tabs = tabs,
                selectedIndex = pagerState.currentPage,
                onSelect = {
                    coroutineScope.launch { pagerState.animateScrollToPage(it) }
                }
            )

            Spacer(Modifier.height(16.dp))

            OrderFormPagerView(tabs, pagerState, state, viewModel)

            Spacer(
                Modifier
                    .imePadding()
                    .navigationBarsPadding()
                    .height(16.dp)
            )
        }
    }
}