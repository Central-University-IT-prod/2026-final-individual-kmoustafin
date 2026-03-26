package com.teils.common.loans.data.repository

import android.annotation.SuppressLint
import android.content.Context
import com.teils.common.loans.data.mapper.mapToLoanModel
import com.teils.common.loans.data.source.assets.loans.LoansAsset
import com.teils.common.loans.domain.repository.LoansRepository
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.LoanType
import javax.inject.Inject

private const val STRING_DIRECTORY_NAME = "string"
private const val DRAWABLE_DIRECTORY_NAME = "drawable"

@SuppressLint("DiscouragedApi")
internal class LoansRepositoryImpl @Inject constructor(
    private val context: Context,
    private val loansAsset: LoansAsset,
) : LoansRepository {

    private val loans: List<LoanModel> by lazy {
        loansAsset.getLoans()
            .getOrDefault(emptyList())
            .map {
                it.mapToLoanModel(
                    name = context.getString(
                        context.resources.getIdentifier(
                            it.nameKey,
                            STRING_DIRECTORY_NAME,
                            context.packageName,
                        )
                    ),
                    imageResource = context.resources.getIdentifier(
                        it.imageKey,
                        DRAWABLE_DIRECTORY_NAME,
                        context.packageName,
                    ),
                )
            }
    }

    override suspend fun getLoansList(): List<LoanModel> = loans

    override suspend fun getLoanByType(type: LoanType): LoanModel? = loans.find { it.type == type }
}