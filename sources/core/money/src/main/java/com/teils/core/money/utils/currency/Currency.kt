package com.teils.core.money.utils.currency

import kotlinx.serialization.Serializable

/** Перечисление всех доступных валют в приложении вместе с их символом */
@Serializable
enum class Currency(val symbol: String) {
    RUB("₽"), USD("$"), EUR("€"), CNY("¥"), USDT("₮")
}