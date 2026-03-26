package com.teils.common.orders.data.mapper

import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.database.data.source.local.room.tables.orders.OrderEntity
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount

internal fun OrderEntity.mapToOrderModel() = OrderModel(
    id = id,
    isNew = isNew,
    type = OrderType.valueOf(type),
    createdAt = createdAt,
    fullName = fullName.value.ifBlank { null },
    firstName = firstName.value.ifBlank { null },
    secondName = secondName.value.ifBlank { null },
    patronymicName = patronymicName.value.ifBlank { null },
    passportSeries = passportSeries.value,
    passportNumber = passportNumber.value,
    passportIssuedBy = passportIssuedBy.value,
    passportDivisionCode = passportDivisionCode.value,
    passportIssueDate = passportIssueDate.value,
    registrationAddress = registrationAddress.value,
    inn = inn.value,
    snils = snils.value,
    phoneNumber = phoneNumber.value,
    email = email.value.ifBlank { null },
    postalCode = postalCode.ifBlank { null },
    employerName = employerName,
    employerINN = employerINN,
    monthlyIncome = MoneyAmount(
        Currency.valueOf(monthlyIncomeCurrency),
        monthlyIncome.value.toBigDecimal()
    ),
    loanAmount = loanAmount.ifBlank { null }?.let {
        MoneyAmount(Currency.valueOf(loanAmountCurrency), it.toBigDecimal())
    },
    loanDurationYears = loanDurationYears.takeIf { it > 0 },
    leasingGoal = leasingGoal.ifBlank { null },
    objectToBuy = objectToBuy.ifBlank { null },
    vehicleToBuy = vehicleToBuy.ifBlank { null },
)