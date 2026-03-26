package com.teils.common.ai.utils.aiwidget

/** Родительский интерфейс для разных режимов работы виджета ИИ */
sealed interface AiWidgetMode {

    /** Режим анализа ключевой ставки и рекомендаций для пользователя исходя из нее */
    data class KeyRateAnalysis(val keyRate: Float) : AiWidgetMode

    /** Режим анализа вероятности одобрения кредитной заявки */
    data class LoanOrderAnalysis(
        val employer: String?,
        val monthlyIncome: String?,
        val loanAmount: String?,
        val loanTermYears: Int?,
        val loanPurpose: String?,
    ) : AiWidgetMode
}