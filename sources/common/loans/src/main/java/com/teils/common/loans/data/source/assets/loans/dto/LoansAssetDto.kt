package com.teils.common.loans.data.source.assets.loans.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class LoansAssetDto(
    val type: String,
    val nameKey: String,
    val maximumAmountRub: String? = null,
    val maximumDurationYears: Int? = null,
    val interestRate: Float,
    val paymentType: String,
    val imageKey: String,
    val colorHex: String,
)