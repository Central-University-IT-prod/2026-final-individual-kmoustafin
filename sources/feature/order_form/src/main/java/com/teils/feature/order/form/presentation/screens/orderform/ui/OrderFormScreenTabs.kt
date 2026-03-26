package com.teils.feature.order.form.presentation.screens.orderform.ui

import androidx.annotation.StringRes
import com.teils.common.loans.utils.loan.LoanType
import com.teils.feature.order.form.R

internal enum class OrderFormScreenTabs(@get:StringRes val nameRes: Int) {
    PASSPORT_INFO(R.string.order_form_screen_passport_page_title),
    PERSONAL_INFO(R.string.order_form_screen_personal_info_page_title),
    LOAN_INFO(R.string.order_form_screen_loan_info_page_title),
}

internal fun getTabsByLoanType(loanType: LoanType): List<OrderFormScreenTabs> {
    return when (loanType) {
        LoanType.CREDIT_CARD -> listOf(
            OrderFormScreenTabs.PASSPORT_INFO,
            OrderFormScreenTabs.PERSONAL_INFO,
        )

        else -> listOf(
            OrderFormScreenTabs.PASSPORT_INFO,
            OrderFormScreenTabs.PERSONAL_INFO,
            OrderFormScreenTabs.LOAN_INFO,
        )
    }
}