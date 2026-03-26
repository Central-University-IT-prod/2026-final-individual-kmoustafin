package com.teils.common.loans.domain.repository

import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.LoanType

interface LoansRepository {
    suspend fun getLoansList(): List<LoanModel>
    suspend fun getLoanByType(type: LoanType): LoanModel?
}