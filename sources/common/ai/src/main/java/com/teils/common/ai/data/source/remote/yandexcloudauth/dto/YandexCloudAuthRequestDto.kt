package com.teils.common.ai.data.source.remote.yandexcloudauth.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class YandexCloudAuthRequestDto(val yandexPassportOauthToken: String)