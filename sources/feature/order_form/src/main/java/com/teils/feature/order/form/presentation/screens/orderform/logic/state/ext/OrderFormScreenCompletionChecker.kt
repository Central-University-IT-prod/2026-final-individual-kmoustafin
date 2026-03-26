package com.teils.feature.order.form.presentation.screens.orderform.logic.state.ext

import com.teils.common.loans.utils.loan.LoanType
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState

internal fun OrderFormScreenState.checkIsOrderFormCompleted(): Boolean {
    if (loan == null) return false

    val commonFields = listOf(
        passportSeries, passportNumber, passportIssuedBy, passportDivisionCode,
        passportIssueDate, registrationAddress, inn, snils, phoneNumber,
        employerName, employerINN, monthlyIncome
    )

    val specificFields = when (loan.type) {
        LoanType.CONSUMER -> listOf(
            fullName,
            email,
            loanAmount,
        )

        LoanType.MORTGAGE -> listOf(
            fullName,
            email,
            objectToBuy,
            loanAmount,
        )

        LoanType.CAR -> listOf(
            firstName,
            secondName,
            patronymicName,
            email,
            vehicleToBuy,
            loanAmount,
        )

        LoanType.CREDIT_CARD -> listOf(
            fullName,
            postalCode,
        )

        LoanType.LEASING -> listOf(
            fullName,
            email,
            loanAmount,
            leasingGoal,
        )
    }

    return (commonFields + specificFields).all { it.text.isNotBlank() && !it.error }
}