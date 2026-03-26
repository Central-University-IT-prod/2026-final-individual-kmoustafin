package com.teils.feature.loan.details.presentation.screens.loandetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.loan.calculator.presentation.views.loancalculator.LoanCalculator
import com.teils.common.loans.utils.loan.LoanType
import com.teils.core.uikit.presentation.buttons.ProdUiButton
import com.teils.core.uikit.presentation.utils.color.toColor
import com.teils.feature.loan.details.R
import com.teils.feature.loan.details.presentation.screens.loandetails.ext.calculatorConfig
import com.teils.feature.loan.details.presentation.screens.loandetails.views.LoanDetailsAboutCentralBankView
import com.teils.feature.loan.details.presentation.screens.loandetails.views.LoanDetailsHeaderView
import com.teils.feature.loan.details.presentation.screens.loandetails.views.LoanDetailsToolbarView
import com.teils.feature.loan.details.presentation.screens.loandetails.views.LoanPrimaryInfoRowView
import com.teils.feature.loan.details.presentation.screens.loandetails.views.PaymentTypeView
import com.teils.feature.loan.details.presentation.screens.loandetails.views.loanDetailsScreenShimmerView
import kotlin.math.absoluteValue

private const val ANIMATION_FINISH_SCROLL_OFFSET = 400f

@Composable
internal fun LoanDetailsScreenView(
    loanType: LoanType,
    navigateToOrderFormScreen: (LoanType) -> Unit,
    navigateBack: () -> Unit,
    viewModel: LoanDetailsScreenViewModel =
        hiltViewModel<LoanDetailsScreenViewModel, LoanDetailsScreenViewModel.Factory>(
            creationCallback = { it.create(loanType) },
        ),
) {
    val loan by viewModel.loan.collectAsStateWithLifecycle()
    val expandCentralBankLoansView
            by viewModel.expandCentralBankLoansView.collectAsStateWithLifecycle()

    val lazyListState = rememberLazyListState()
    val scrollAnimationProgress by remember {
        derivedStateOf {
            lazyListState.layoutInfo.visibleItemsInfo.firstOrNull()
                ?.run { (index * size + offset.absoluteValue) / ANIMATION_FINISH_SCROLL_OFFSET }
                ?.coerceIn(0f, 1f) ?: 0f
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LoanDetailsToolbarView(loan, scrollAnimationProgress, navigateBack)

        LazyColumn(
            state = lazyListState,
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            userScrollEnabled = loan != null,
        ) {
            loan?.let { loan ->
                item { LoanDetailsHeaderView(loan, scrollAnimationProgress) }

                if (loan.maximumAmount != null || loan.maximumDurationYears != null) {
                    item { LoanPrimaryInfoRowView(loan) }
                }

                item {
                    PaymentTypeView(
                        paymentType = loan.paymentType,
                        primaryColor = loan.colorHex.toColor(),
                    )
                }

                item {
                    LoanDetailsAboutCentralBankView(
                        expandCentralBankLoansView,
                        viewModel::toggleCentralBankDisclaimer,
                    )
                }

                item {
                    LoanCalculator(
                        accentColor = loan.colorHex.toColor(),
                        config = loan.calculatorConfig,
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                }
            } ?: loanDetailsScreenShimmerView()

            item {
                Spacer(
                    Modifier
                        .navigationBarsPadding()
                        .height(88.dp)
                )
            }
        }

        Spacer(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(72.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, MaterialTheme.colorScheme.background)
                    )
                )
        )

        ProdUiButton(
            text = stringResource(R.string.loan_details_screen_order_button),
            onClick = { navigateToOrderFormScreen(loanType) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(16.dp)
                .fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.onBackground,
            contentColor = MaterialTheme.colorScheme.background,
        )
    }
}