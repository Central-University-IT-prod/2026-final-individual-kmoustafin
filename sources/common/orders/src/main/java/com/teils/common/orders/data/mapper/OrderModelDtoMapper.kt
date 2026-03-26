package com.teils.common.orders.data.mapper

import com.teils.common.orders.data.source.local.files.orders.dto.OrderFileSourceDto
import com.teils.common.orders.utils.order.OrderModel
import java.time.format.DateTimeFormatter

internal val orderDateFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME

internal fun OrderModel.mapToOrderDto() = OrderFileSourceDto(
    id = id,
    type = type.name,
    createdAt = createdAt.format(orderDateFormatter),
    fullName = fullName.orEmpty(),
    firstName = firstName.orEmpty(),
    secondName = secondName.orEmpty(),
    patronymicName = patronymicName.orEmpty(),
    passportSeries = passportSeries,
    passportNumber = passportNumber,
    passportIssuedBy = passportIssuedBy,
    passportDivisionCode = passportDivisionCode,
    passportIssueDate = passportIssueDate,
    registrationAddress = registrationAddress,
    inn = inn,
    snils = snils,
    email = email.orEmpty(),
    phoneNumber = phoneNumber,
    postalCode = postalCode.orEmpty(),
    employerName = employerName,
    employerINN = employerINN,
    monthlyIncome = monthlyIncome.value.toPlainString(),
    monthlyIncomeCurrency = monthlyIncome.currency.name,
    loanAmount = loanAmount?.value?.toPlainString().orEmpty(),
    loanAmountCurrency = loanAmount?.currency?.name.orEmpty(),
    loanDurationYears = loanDurationYears?.toString().orEmpty(),
    leasingGoal = leasingGoal.orEmpty(),
    objectToBuy = objectToBuy.orEmpty(),
    vehicleToBuy = vehicleToBuy.orEmpty(),
)