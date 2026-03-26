package com.teils.feature.analytics.data.source.remote.keyrate.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class KeyRateResponseDto(
    val method: String,
    val rate: String,
    val date: String,
)