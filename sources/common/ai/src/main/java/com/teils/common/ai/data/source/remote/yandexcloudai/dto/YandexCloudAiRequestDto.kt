package com.teils.common.ai.data.source.remote.yandexcloudai.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class YandexCloudAiChatRequestDto(
    val modelUri: String,
    val messages: List<YandexCloudAiMessageRequestDto>
)

@Serializable
internal data class YandexCloudAiMessageRequestDto(val role: String, val text: String)