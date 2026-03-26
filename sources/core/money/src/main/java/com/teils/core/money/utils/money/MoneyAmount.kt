package com.teils.core.money.utils.money

import com.teils.core.money.utils.currency.Currency
import java.math.BigDecimal

/**
 * # MoneyAmount
 *
 * Значение денежной суммы
 *
 * @param currency валюта в которой сумма указана
 * @param value само значение суммы
 */
data class MoneyAmount(
    val currency: Currency,
    val value: BigDecimal,
)