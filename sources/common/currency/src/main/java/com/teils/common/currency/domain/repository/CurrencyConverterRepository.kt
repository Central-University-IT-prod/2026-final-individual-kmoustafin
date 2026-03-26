package com.teils.common.currency.domain.repository

import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount

interface CurrencyConverterRepository {
    suspend fun convertCurrency(
        sourceAmount: MoneyAmount,
        targetCurrency: Currency,
    ): Result<MoneyAmount>
}