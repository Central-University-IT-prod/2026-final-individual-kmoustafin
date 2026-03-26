package com.teils.common.ai.data.source.remote.yandexcloudauth

import com.teils.common.ai.data.source.remote.yandexcloudauth.dto.YandexCloudAuthRequestDto
import com.teils.common.ai.data.source.remote.yandexcloudauth.dto.YandexCloudAuthResponseDto
import com.teils.core.network.NetworkConfig
import com.teils.core.network.NetworkSecrets
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import javax.inject.Inject

internal class YandexCloudAuthApi @Inject constructor(private val httpClient: HttpClient) {

    companion object {
        private const val YANDEX_CLOUD_AUTH_IAM_ENDPOINT =
            "${NetworkConfig.YANDEX_CLOUD_AUTH_API_BASE_URL}/tokens"
    }

    suspend fun getIAMToken(): Result<YandexCloudAuthResponseDto> = runCatching {
        httpClient.post(YANDEX_CLOUD_AUTH_IAM_ENDPOINT) {
            setBody(YandexCloudAuthRequestDto(NetworkSecrets.YANDEX_CLOUD_API_KEY))
        }.body()
    }
}