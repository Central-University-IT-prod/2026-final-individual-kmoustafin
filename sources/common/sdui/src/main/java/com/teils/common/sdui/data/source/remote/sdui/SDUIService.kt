package com.teils.common.sdui.data.source.remote.sdui

import com.teils.core.network.NetworkConfig
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import org.json.JSONObject
import javax.inject.Inject

internal class SDUIService @Inject constructor(private val httpClient: HttpClient) {

    suspend fun loadComponentById(id: String, language: String): Result<JSONObject> = runCatching {
        JSONObject(
            httpClient.get("${NetworkConfig.SDUI_SERVICE_BASE_URL}/$language/$id.json").bodyAsText()
        )
    }
}