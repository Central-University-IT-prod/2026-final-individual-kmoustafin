package com.teils.feature.loan.details.presentation.screens.loandetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.loans.domain.repository.LoansRepository
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.LoanType
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@HiltViewModel(assistedFactory = LoanDetailsScreenViewModel.Factory::class)
internal class LoanDetailsScreenViewModel @AssistedInject constructor(
    @Assisted private val loanType: LoanType,
    private val loansRepository: LoansRepository
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(loanType: LoanType): LoanDetailsScreenViewModel
    }

    private val _loan = MutableStateFlow<LoanModel?>(null)
    val loan: StateFlow<LoanModel?> = _loan

    private val _expandCentralBankLoansView = MutableStateFlow(false)
    val expandCentralBankLoansView: StateFlow<Boolean> = _expandCentralBankLoansView

    init {
        viewModelScope.launch {
            _loan.value = withContext(Dispatchers.IO) { loansRepository.getLoanByType(loanType) }
        }
    }

    fun toggleCentralBankDisclaimer() = _expandCentralBankLoansView.update { !it }
}