package com.teils.common.sdui.domain.repository

import org.json.JSONObject

internal interface SDUIRepository {
    suspend fun loadComponentById(id: String, language: String): Result<JSONObject>
}