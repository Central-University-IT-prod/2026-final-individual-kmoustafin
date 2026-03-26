package com.teils.feature.navigation.presentation

import androidx.navigation3.runtime.NavKey
import com.teils.common.loans.utils.loan.LoanType
import kotlinx.serialization.Serializable

/**
 * # BaseScreen
 *
 * Компонент корневого навигационного графа (BaseNavHost)
 *
 * См. [Полная схема навигации](https://unidraw.io/app/board/dd07890fcc922718a51f?elementId=ahRG95V7t6dwxsHm7almd)
 */
internal sealed interface BaseScreen : NavKey {
    @Serializable
    object TabsContainer : BaseScreen

    @Serializable
    data class LoanDetailsScreen(val loanType: LoanType) : BaseScreen

    @Serializable
    data class OrderFormScreen(val loanType: LoanType) : BaseScreen

    @Serializable
    data class OrderPreviewScreen(val orderId: Long) : BaseScreen

    @Serializable
    data class OrderDetailsScreen(val orderId: Long) : BaseScreen
}