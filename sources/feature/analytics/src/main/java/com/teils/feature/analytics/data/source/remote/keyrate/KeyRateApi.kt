package com.teils.feature.analytics.data.source.remote.keyrate

import com.teils.core.network.NetworkConfig
import com.teils.feature.analytics.data.source.remote.keyrate.dto.KeyRateResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json
import javax.inject.Inject

internal class KeyRateApi @Inject constructor(private val httpClient: HttpClient) {

    companion object {
        private const val CB_KEY_RATE_ENDPOINT =
            "${NetworkConfig.CB_KEY_RATE_API_BASE_URL}/cbrfkeyrate"
    }

    suspend fun getKeyRate(): Result<KeyRateResponseDto> = runCatching {
        val responseText = httpClient.get(CB_KEY_RATE_ENDPOINT).bodyAsText()
        Json.decodeFromString<KeyRateResponseDto>(responseText)
    }
}