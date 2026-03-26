package com.teils.common.suggestions.data.source.remote.suggestionsapi

import com.teils.common.suggestions.data.source.remote.suggestionsapi.dto.SuggestionsRequestDto
import com.teils.common.suggestions.data.source.remote.suggestionsapi.dto.SuggestionsResponseDto
import com.teils.core.network.NetworkConfig
import com.teils.core.network.NetworkSecrets
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import javax.inject.Inject

internal class SuggestionsApi @Inject constructor(private val httpClient: HttpClient) {

    suspend fun suggest(
        query: String,
        feature: SuggestionsApiFeature,
    ): Result<SuggestionsResponseDto> = runCatching {
        httpClient.post("${NetworkConfig.SUGGESTIONS_API_BASE_URL}${feature.url}") {
            header("Authorization", "Token ${NetworkSecrets.DADATA_API_KEY}")
            setBody(SuggestionsRequestDto(query))
        }.body()
    }
}