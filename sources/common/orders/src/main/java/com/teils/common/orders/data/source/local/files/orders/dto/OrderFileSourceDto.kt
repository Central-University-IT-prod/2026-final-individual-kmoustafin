package com.teils.common.orders.data.source.local.files.orders.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class OrderFileSourceDto(
    val id: Long = 0,
    val type: String,
    val createdAt: String,

    val fullName: String = "",
    val firstName: String = "",
    val secondName: String = "",
    val patronymicName: String = "",
    val passportSeries: String,
    val passportNumber: String,
    val passportIssuedBy: String,
    val passportDivisionCode: String,
    val passportIssueDate: String,
    val registrationAddress: String,
    val inn: String,
    val snils: String,

    val email: String = "",
    val phoneNumber: String,
    val postalCode: String = "",
    val employerName: String,
    val employerINN: String,
    val monthlyIncome: String,
    val monthlyIncomeCurrency: String,

    val loanAmount: String = "",
    val loanAmountCurrency: String = "",
    val loanDurationYears: String = "",
    val leasingGoal: String = "",
    val objectToBuy: String = "",
    val vehicleToBuy: String = "",
)