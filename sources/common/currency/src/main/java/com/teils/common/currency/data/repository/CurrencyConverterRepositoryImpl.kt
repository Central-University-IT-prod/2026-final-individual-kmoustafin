package com.teils.common.currency.data.repository

import com.teils.common.currency.data.source.remote.currencyconverter.CurrencyConverterApi
import com.teils.common.currency.domain.repository.CurrencyConverterRepository
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import java.math.BigDecimal
import javax.inject.Inject

internal class CurrencyConverterRepositoryImpl @Inject constructor(
    private val currencyConverterApi: CurrencyConverterApi,
) : CurrencyConverterRepository {

    override suspend fun convertCurrency(
        sourceAmount: MoneyAmount,
        targetCurrency: Currency,
    ): Result<MoneyAmount> =
        currencyConverterApi.convertCurrency(
            sourceAmount.currency,
            sourceAmount.value,
            targetCurrency,
        ).map {
            MoneyAmount(
                currency = targetCurrency,
                value = BigDecimal.valueOf(it.result),
            )
        }
}