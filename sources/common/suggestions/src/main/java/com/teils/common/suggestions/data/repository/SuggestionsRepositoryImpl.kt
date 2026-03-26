package com.teils.common.suggestions.data.repository

import com.teils.common.suggestions.data.source.remote.suggestionsapi.SuggestionsApi
import com.teils.common.suggestions.data.source.remote.suggestionsapi.SuggestionsApiFeature
import com.teils.common.suggestions.domain.repository.SuggestionsRepository
import com.teils.common.suggestions.utils.suggestion.SuggestionsType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class SuggestionsRepositoryImpl @Inject constructor(
    private val suggestionsApi: SuggestionsApi,
) : SuggestionsRepository {

    override suspend fun suggest(query: String, mode: SuggestionsType): Result<List<String>> =
        withContext(Dispatchers.IO) {
            if (query.isBlank()) return@withContext Result.success(emptyList())
            suggestionsApi.suggest(query, mode.apiFeature).map { result ->
                result.suggestions.map { it.value }
            }
        }

    private val SuggestionsType.apiFeature: SuggestionsApiFeature
        get() = when (this) {
            SuggestionsType.NAME -> SuggestionsApiFeature.NAME
            SuggestionsType.ADDRESS -> SuggestionsApiFeature.ADDRESS
            SuggestionsType.EMAIL -> SuggestionsApiFeature.EMAIL
            SuggestionsType.COMPANY -> SuggestionsApiFeature.PARTY
            SuggestionsType.FMS_UNIT -> SuggestionsApiFeature.FMS_UNIT
            SuggestionsType.POSTAL_UNIT -> SuggestionsApiFeature.POSTAL_UNIT
            SuggestionsType.CAR_BRAND -> SuggestionsApiFeature.CAR_BRAND
        }
}