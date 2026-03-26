package com.teils.feature.order.form.presentation.screens.orderform.logic.state.ext

import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.money.MoneyAmount
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState
import java.time.LocalDateTime

internal fun OrderFormScreenState.toOrderModel(id: Long = 0): OrderModel? =
    loan?.let {
        OrderModel(
            id = id,
            isNew = true,
            type = loan.type.asOrder(),
            createdAt = LocalDateTime.now(),
            fullName = fullName.text.ifBlank { null },
            firstName = firstName.text.ifBlank { null },
            secondName = secondName.text.ifBlank { null },
            patronymicName = patronymicName.text.ifBlank { null },
            passportSeries = passportSeries.text,
            passportNumber = passportNumber.text,
            passportIssuedBy = passportIssuedBy.text,
            passportDivisionCode = passportDivisionCode.text,
            passportIssueDate = passportIssueDate.text,
            registrationAddress = registrationAddress.text,
            inn = inn.text,
            snils = snils.text,
            phoneNumber = phoneNumber.text,
            email = email.text.ifBlank { null },
            postalCode = postalCode.text.ifBlank { null },
            employerName = employerName.text,
            employerINN = employerINN.text,
            monthlyIncome = MoneyAmount(monthlyIncomeCurrency, monthlyIncome.text.toBigDecimal()),
            loanAmount = loanAmount.text.ifBlank { null }
                ?.let { MoneyAmount(loanAmountCurrency, it.toBigDecimal()) },
            loanDurationYears = loanDurationYears.takeIf { it > 0 },
            leasingGoal = leasingGoal.text.ifBlank { null },
            objectToBuy = objectToBuy.text.ifBlank { null },
            vehicleToBuy = vehicleToBuy.text.ifBlank { null },
        )
    }


private fun LoanType.asOrder(): OrderType = when (this) {
    LoanType.CONSUMER -> OrderType.CONSUMER_LOAN
    LoanType.MORTGAGE -> OrderType.MORTGAGE_LOAN
    LoanType.CAR -> OrderType.CAR_LOAN
    LoanType.CREDIT_CARD -> OrderType.CREDIT_CARD
    LoanType.LEASING -> OrderType.LEASING
}