package com.teils.common.currency.data.source.remote.currencyconverter

import com.teils.common.currency.data.source.remote.currencyconverter.dto.CurrencyConverterResponseDto
import com.teils.core.money.utils.currency.Currency
import com.teils.core.network.NetworkConfig
import com.teils.core.network.NetworkSecrets
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import java.math.BigDecimal
import javax.inject.Inject

internal class CurrencyConverterApi @Inject constructor(private val httpClient: HttpClient) {

    companion object {
        private const val UNIRATE_CURRENCY_CONVERTOR_ENDPOINT =
            "${NetworkConfig.UNIRATE_API_BASE_URL}/convert"
    }

    suspend fun convertCurrency(
        sourceCurrency: Currency,
        sourceValue: BigDecimal,
        targetCurrency: Currency,
    ): Result<CurrencyConverterResponseDto> = runCatching {
        httpClient.get(UNIRATE_CURRENCY_CONVERTOR_ENDPOINT) {
            parameter("api_key", NetworkSecrets.UNIRATE_API_KEY)
            parameter("amount", sourceValue)
            parameter("from", sourceCurrency)
            parameter("to", targetCurrency.name)
            parameter("format", "json")
        }.body()
    }
}