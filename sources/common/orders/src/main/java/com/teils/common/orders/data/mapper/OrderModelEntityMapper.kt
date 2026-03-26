package com.teils.common.orders.data.mapper

import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.database.data.source.local.room.encryption.models.encrypted
import com.teils.core.database.data.source.local.room.tables.orders.OrderEntity

internal fun OrderModel.mapToOrderEntity() = OrderEntity(
    id = id,
    isNew = isNew,
    type = type.name,
    createdAt = createdAt,
    fullName = fullName.orEmpty().encrypted,
    firstName = firstName.orEmpty().encrypted,
    secondName = secondName.orEmpty().encrypted,
    patronymicName = patronymicName.orEmpty().encrypted,
    passportSeries = passportSeries.encrypted,
    passportNumber = passportNumber.encrypted,
    passportIssuedBy = passportIssuedBy.encrypted,
    passportDivisionCode = passportDivisionCode.encrypted,
    passportIssueDate = passportIssueDate.encrypted,
    registrationAddress = registrationAddress.encrypted,
    inn = inn.encrypted,
    snils = snils.encrypted,
    email = email.orEmpty().encrypted,
    phoneNumber = phoneNumber.encrypted,
    postalCode = postalCode.orEmpty(),
    employerName = employerName,
    employerINN = employerINN,
    monthlyIncome = monthlyIncome.value.toPlainString().encrypted,
    monthlyIncomeCurrency = monthlyIncome.currency.name,
    loanAmount = loanAmount?.value?.toPlainString().orEmpty(),
    loanAmountCurrency = loanAmount?.currency?.name.orEmpty(),
    loanDurationYears = loanDurationYears ?: 0,
    leasingGoal = leasingGoal.orEmpty(),
    objectToBuy = objectToBuy.orEmpty(),
    vehicleToBuy = vehicleToBuy.orEmpty(),
)