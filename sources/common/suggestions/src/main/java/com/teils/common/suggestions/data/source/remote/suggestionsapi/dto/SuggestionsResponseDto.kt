package com.teils.common.suggestions.data.source.remote.suggestionsapi.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class SuggestionsResponseDto(
    val suggestions: List<Suggestion>,
)

@Serializable
internal data class Suggestion(
    val value: String,
)