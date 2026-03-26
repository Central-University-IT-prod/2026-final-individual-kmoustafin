package com.teils.common.currency.data.source.remote.currencyconverter.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class CurrencyConverterResponseDto(val result: Double)