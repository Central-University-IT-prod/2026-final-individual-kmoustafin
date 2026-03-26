package com.teils.common.orders.utils.order

import kotlinx.serialization.Serializable

/** Класс содержит в себе все доступные типы кредитных заявок */
@Serializable
enum class OrderType {
    CONSUMER_LOAN, MORTGAGE_LOAN, CAR_LOAN, CREDIT_CARD, LEASING
}