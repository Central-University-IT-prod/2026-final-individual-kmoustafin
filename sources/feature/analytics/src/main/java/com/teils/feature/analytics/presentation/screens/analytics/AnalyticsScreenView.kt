package com.teils.feature.analytics.presentation.screens.analytics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.core.network.utils.loading.LoadingState
import com.teils.feature.analytics.presentation.screens.analytics.views.AnalyticsAiAnalysisView
import com.teils.feature.analytics.presentation.screens.analytics.views.AnalyticsInfoCardView
import com.teils.feature.analytics.presentation.screens.analytics.views.AnalyticsKeyRateView
import com.teils.feature.analytics.presentation.screens.analytics.views.AnalyticsLoanRiskGradesView
import com.teils.feature.analytics.presentation.screens.analytics.views.AnalyticsScreenErrorView
import com.teils.feature.analytics.presentation.screens.analytics.views.analyticsScreenShimmerView

@Composable
internal fun AnalyticsScreenView(
    contentPadding: PaddingValues,
    viewModel: AnalyticsScreenViewModel = hiltViewModel(),
) {
    val keyRate by viewModel.keyRate.collectAsStateWithLifecycle()
    val loanRiskGrades by viewModel.loanRiskGrades.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        userScrollEnabled = keyRate is LoadingState.Loaded,
    ) {
        item { Spacer(Modifier.statusBarsPadding()) }

        when (val fixedKeyRate = keyRate) {
            is LoadingState.Loaded -> {
                item { AnalyticsKeyRateView(fixedKeyRate.data) }

                item { AnalyticsLoanRiskGradesView(loanRiskGrades) }

                item { AnalyticsAiAnalysisView(fixedKeyRate.data) }
            }

            is LoadingState.Loading -> analyticsScreenShimmerView()

            else -> item { AnalyticsScreenErrorView(viewModel::loadInfo) }
        }

        item { AnalyticsInfoCardView() }

        item { Spacer(Modifier.height(contentPadding.calculateBottomPadding())) }
    }
}