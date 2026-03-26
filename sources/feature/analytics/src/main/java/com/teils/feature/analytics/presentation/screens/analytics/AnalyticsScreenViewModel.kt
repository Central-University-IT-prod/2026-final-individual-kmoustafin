package com.teils.feature.analytics.presentation.screens.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.core.network.utils.loading.LoadingState
import com.teils.feature.analytics.domain.loangrades.LoanGrade
import com.teils.feature.analytics.domain.loangrades.LoanGradesUseCase
import com.teils.feature.analytics.domain.repository.AnalyticsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class AnalyticsScreenViewModel @Inject constructor(
    private val analyticsRepository: AnalyticsRepository,
    private val loanGradesUseCase: LoanGradesUseCase,
) : ViewModel() {
    private val _keyRate = MutableStateFlow<LoadingState<Float>>(LoadingState.Loading)
    val keyRate: StateFlow<LoadingState<Float>> = _keyRate

    private val _loanRiskGrades = MutableStateFlow<Map<LoanGrade, Float>?>(null)
    val loanRiskGrades: StateFlow<Map<LoanGrade, Float>?> = _loanRiskGrades

    init {
        loadInfo()
    }

    fun loadInfo() = viewModelScope.launch(Dispatchers.IO) {
        _keyRate.value = LoadingState.Loading

        analyticsRepository.getKeyRate()
            .onSuccess {
                _keyRate.value = LoadingState.Loaded(it)
                _loanRiskGrades.value = loanGradesUseCase.getGradesDivision(it)
            }
            .onFailure { _keyRate.value = LoadingState.Error }
    }
}