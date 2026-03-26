package com.teils.common.ai.data.source.remote.yandexcloudai

import com.teils.common.ai.data.source.remote.yandexcloudai.dto.YandexCloudAiChatRequestDto
import com.teils.common.ai.data.source.remote.yandexcloudai.dto.YandexCloudAiChatResponseDto
import com.teils.common.ai.data.source.remote.yandexcloudai.dto.YandexCloudAiMessageRequestDto
import com.teils.core.network.NetworkConfig
import com.teils.core.network.NetworkSecrets
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import javax.inject.Inject

internal class YandexCloudAiApi @Inject constructor(private val httpClient: HttpClient) {

    companion object {
        private const val YANDEX_CLOUD_AI_MODELS_ENDPOINT =
            "${NetworkConfig.YANDEX_CLOUD_AI_API_BASE_URL}/completion"

        private const val YANDEX_CLOUD_MODEL_URI =
            "gpt://${NetworkSecrets.YANDEX_CLOUD_CATALOG_ID}/yandexgpt-lite/latest"

        private const val AI_CHAT_ROLE_USER = "user"
    }

    suspend fun askAi(
        iamToken: String,
        prompt: String
    ): Result<YandexCloudAiChatResponseDto> = runCatching {
        httpClient.post(YANDEX_CLOUD_AI_MODELS_ENDPOINT) {
            bearerAuth(iamToken)
            setBody(
                YandexCloudAiChatRequestDto(
                    modelUri = YANDEX_CLOUD_MODEL_URI,
                    messages = listOf(YandexCloudAiMessageRequestDto(AI_CHAT_ROLE_USER, prompt)),
                )
            )
        }.body()
    }
}