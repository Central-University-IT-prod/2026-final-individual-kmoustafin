package com.teils.common.ai.data.source.remote.yandexcloudai.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class YandexCloudAiChatResponseDto(val result: YandexCloudAiChatResultResponseDto)

@Serializable
internal data class YandexCloudAiChatResultResponseDto(
    val alternatives: List<YandexCloudAiAlternativeResponseDto>
)

@Serializable
internal data class YandexCloudAiAlternativeResponseDto(
    val message: YandexCloudAiMessageResponseDto
)

@Serializable
internal data class YandexCloudAiMessageResponseDto(val role: String, val text: String)