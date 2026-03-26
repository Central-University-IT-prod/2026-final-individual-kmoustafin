package com.teils.common.ai.data.repository

import com.teils.common.ai.data.source.remote.yandexcloudai.YandexCloudAiApi
import com.teils.common.ai.data.source.remote.yandexcloudauth.YandexCloudAuthApi
import com.teils.common.ai.domain.repository.AiRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class AiRepositoryImpl @Inject constructor(
    private val yandexCloudAuthApi: YandexCloudAuthApi,
    private val yandexCloudAiApi: YandexCloudAiApi,
) : AiRepository {

    override suspend fun askAi(prompt: String): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val iamToken = yandexCloudAuthApi.getIAMToken().getOrThrow().iamToken

            yandexCloudAiApi.askAi(iamToken, prompt)
                .getOrThrow()
                .result
                .alternatives
                .last()
                .message
                .text
        }
    }
}