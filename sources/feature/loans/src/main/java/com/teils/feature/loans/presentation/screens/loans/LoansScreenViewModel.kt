package com.teils.feature.loans.presentation.screens.loans

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teils.common.loans.domain.repository.LoansRepository
import com.teils.common.loans.utils.loan.LoanModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
internal class LoansScreenViewModel @Inject constructor(
    private val loansRepository: LoansRepository
) : ViewModel() {

    private val _loans = MutableStateFlow(emptyList<LoanModel>())
    val loans: StateFlow<List<LoanModel>> = _loans

    init {
        viewModelScope.launch {
            _loans.value = withContext(Dispatchers.IO) { loansRepository.getLoansList() }
        }
    }
}