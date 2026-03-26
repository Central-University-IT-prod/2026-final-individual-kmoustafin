package com.teils.feature.analytics.domain.loangrades

/**
 * # LoanGradesUseCase
 *
 * Скрывает в себе алгоритм оценки риска по кредиту в зависимости от его ставки
 */
internal interface LoanGradesUseCase {
    
    /**
     * Возвращает рекомендуемые ставки по кредиту для каждой категории риска
     *
     * @param keyRate ключевая ставка в процентах (например 15.5)
     * @return Map<LoanGrade, Float> с максимальными ставками для каждой из категорий
     */
    fun getGradesDivision(keyRate: Float): Map<LoanGrade, Float>
}