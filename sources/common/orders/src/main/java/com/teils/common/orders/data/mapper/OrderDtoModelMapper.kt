package com.teils.common.orders.data.mapper

import com.teils.common.orders.data.source.local.files.orders.dto.OrderFileSourceDto
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import java.time.LocalDateTime

internal fun OrderFileSourceDto.mapToOrderModel() = OrderModel(
    id = id,
    isNew = true,
    type = OrderType.valueOf(type),
    createdAt = LocalDateTime.parse(createdAt, orderDateFormatter),
    fullName = fullName.ifBlank { null },
    firstName = firstName.ifBlank { null },
    secondName = secondName.ifBlank { null },
    patronymicName = patronymicName.ifBlank { null },
    passportSeries = passportSeries,
    passportNumber = passportNumber,
    passportIssuedBy = passportIssuedBy,
    passportDivisionCode = passportDivisionCode,
    passportIssueDate = passportIssueDate,
    registrationAddress = registrationAddress,
    inn = inn,
    snils = snils,
    phoneNumber = phoneNumber,
    email = email.ifBlank { null },
    postalCode = postalCode.ifBlank { null },
    employerName = employerName,
    employerINN = employerINN,
    monthlyIncome = MoneyAmount(
        Currency.valueOf(monthlyIncomeCurrency),
        monthlyIncome.toBigDecimal()
    ),
    loanAmount = loanAmount.ifBlank { null }?.let {
        MoneyAmount(Currency.valueOf(loanAmountCurrency), it.toBigDecimal())
    },
    loanDurationYears = loanDurationYears.ifBlank { null }?.toInt(),
    leasingGoal = leasingGoal.ifBlank { null },
    objectToBuy = objectToBuy.ifBlank { null },
    vehicleToBuy = vehicleToBuy.ifBlank { null },
)