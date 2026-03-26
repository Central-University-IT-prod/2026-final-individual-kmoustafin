package com.teils.feature.analytics.domain.loangrades

internal class LoanGradesUseCaseImpl : LoanGradesUseCase {

    companion object {
        private const val LOW_RISK_OVERHEAD = 2.0f
        private const val MEDIUM_RISK_OVERHEAD = 6.0f
        private const val HIGH_RISK_OVERHEAD = 10.0f
    }

    override fun getGradesDivision(keyRate: Float): Map<LoanGrade, Float> {
        return mapOf(
            LoanGrade.LOW_RISK to keyRate + LOW_RISK_OVERHEAD,
            LoanGrade.MEDIUM_RISK to keyRate + MEDIUM_RISK_OVERHEAD,
            LoanGrade.HIGH_RISK to keyRate + HIGH_RISK_OVERHEAD,
        )
    }
}