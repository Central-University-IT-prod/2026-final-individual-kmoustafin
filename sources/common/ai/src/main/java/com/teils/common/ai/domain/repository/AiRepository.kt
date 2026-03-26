package com.teils.common.ai.domain.repository

internal interface AiRepository {
    suspend fun askAi(prompt: String): Result<String>
}