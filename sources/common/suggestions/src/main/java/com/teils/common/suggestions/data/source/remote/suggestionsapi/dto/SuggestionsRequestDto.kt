package com.teils.common.suggestions.data.source.remote.suggestionsapi.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class SuggestionsRequestDto(
    val query: String,
)