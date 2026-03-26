package com.teils.common.ai.data.source.remote.yandexcloudauth.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class YandexCloudAuthResponseDto(val iamToken: String)