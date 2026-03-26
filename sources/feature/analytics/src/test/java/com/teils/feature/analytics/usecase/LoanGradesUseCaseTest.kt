package com.teils.feature.analytics.usecase

import com.teils.feature.analytics.domain.loangrades.LoanGrade
import com.teils.feature.analytics.domain.loangrades.LoanGradesUseCase
import com.teils.feature.analytics.domain.loangrades.LoanGradesUseCaseImpl
import org.junit.Test
import kotlin.test.assertEquals

class LoanGradesUseCaseTest {

    private val useCase: LoanGradesUseCase = LoanGradesUseCaseImpl()

    @Test
    fun getGradesDivision_shouldReturnCorrectGradesForGivenKeyRate() {
        // GIVEN
        val keyRate = 15.5f

        // WHEN
        val grades = useCase.getGradesDivision(keyRate)

        // THEN
        assertEquals(3, grades.size)
        assertEquals(17.5f, grades[LoanGrade.LOW_RISK])
        assertEquals(21.5f, grades[LoanGrade.MEDIUM_RISK])
        assertEquals(25.5f, grades[LoanGrade.HIGH_RISK])
    }

    @Test
    fun getGradesDivision_withZeroKeyRate_shouldReturnCorrectGrades() {
        // GIVEN
        val keyRate = 0.0f

        // WHEN
        val grades = useCase.getGradesDivision(keyRate)

        // THEN
        assertEquals(2.0f, grades[LoanGrade.LOW_RISK])
        assertEquals(6.0f, grades[LoanGrade.MEDIUM_RISK])
        assertEquals(10.0f, grades[LoanGrade.HIGH_RISK])
    }

    @Test
    fun getGradesDivision_withNegativeKeyRate_shouldReturnGradesAdjustedCorrectly() {
        // GIVEN
        val keyRate = -5.0f

        // WHEN
        val grades = useCase.getGradesDivision(keyRate)

        // THEN
        assertEquals(-3.0f, grades[LoanGrade.LOW_RISK])
        assertEquals(1.0f, grades[LoanGrade.MEDIUM_RISK])
        assertEquals(5.0f, grades[LoanGrade.HIGH_RISK])
    }
}