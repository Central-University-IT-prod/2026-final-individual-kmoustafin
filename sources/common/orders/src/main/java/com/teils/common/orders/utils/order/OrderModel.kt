package com.teils.common.orders.utils.order

import com.teils.core.money.utils.money.MoneyAmount
import java.time.LocalDateTime

/**
 * # OrderModel
 *
 * Модель данных о кредитной заявке.
 * Опциональные поля могут отсутствовать у некоторых типов кредита.
 */
data class OrderModel(
    val id: Long,
    val isNew: Boolean = true,
    val type: OrderType,
    val createdAt: LocalDateTime,

    val fullName: String? = null,
    val firstName: String? = null,
    val secondName: String? = null,
    val patronymicName: String? = null,
    val passportSeries: String,
    val passportNumber: String,
    val passportIssuedBy: String,
    val passportDivisionCode: String,
    val passportIssueDate: String,
    val registrationAddress: String,
    val inn: String,
    val snils: String,

    val phoneNumber: String,
    val email: String? = null,
    val postalCode: String? = null,
    val employerName: String,
    val employerINN: String,
    val monthlyIncome: MoneyAmount,

    val loanAmount: MoneyAmount? = null,
    val loanDurationYears: Int? = null,
    val leasingGoal: String? = null,
    val objectToBuy: String? = null,
    val vehicleToBuy: String? = null,
)