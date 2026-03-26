package com.teils.common.ai.presentation.views.aiwidget

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.ai.R
import com.teils.common.ai.domain.repository.AiRepository
import com.teils.common.ai.utils.aiwidget.AiWidgetMode
import com.teils.core.network.utils.loading.LoadingState
import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.core.vibration.presentation.ProdVibratorMode
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = AiWidgetViewModel.Factory::class)
internal class AiWidgetViewModel @AssistedInject constructor(
    context: Application,
    @Assisted private val mode: AiWidgetMode,
    private val aiRepository: AiRepository,
    private val prodVibrator: ProdVibrator,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(mode: AiWidgetMode): AiWidgetViewModel
    }

    private val _aiResponse = MutableStateFlow<LoadingState<String>>(LoadingState.None)
    val aiResponse: StateFlow<LoadingState<String>> = _aiResponse

    fun askAi() = viewModelScope.launch {
        _aiResponse.value = LoadingState.Loading

        prodVibrator.vibrate(ProdVibratorMode.HEAVY_CLICK)

        _aiResponse.value = aiRepository.askAi(prompt).fold(
            onSuccess = { LoadingState.Loaded(it) },
            onFailure = { LoadingState.Error }
        )
    }

    private val prompt: String = when (mode) {
        is AiWidgetMode.KeyRateAnalysis -> context.getString(
            R.string.ai_widget_prompt_analyze_loan_offers,
            mode.keyRate.toString(),
        )

        is AiWidgetMode.LoanOrderAnalysis -> context.getString(
            R.string.ai_widget_prompt_analyze_loan_order,
            mode.employer.orEmpty(),
            mode.monthlyIncome.orEmpty(),
            mode.loanAmount.orEmpty(),
            mode.loanTermYears ?: "",
            mode.loanPurpose.orEmpty(),
        )
    }
}