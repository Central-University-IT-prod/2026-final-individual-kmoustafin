package com.teils.common.suggestions.domain.repository

import com.teils.common.suggestions.utils.suggestion.SuggestionsType

interface SuggestionsRepository {
    suspend fun suggest(query: String, mode: SuggestionsType): Result<List<String>>
}