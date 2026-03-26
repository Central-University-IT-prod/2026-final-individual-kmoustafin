package com.teils.common.sdui.data.repository

import com.teils.common.sdui.data.source.remote.sdui.SDUIService
import com.teils.common.sdui.domain.repository.SDUIRepository
import org.json.JSONObject
import javax.inject.Inject

internal class SDUIRepositoryImpl @Inject constructor(
    private val sduiService: SDUIService,
) : SDUIRepository {

    override suspend fun loadComponentById(id: String, language: String): Result<JSONObject> =
        sduiService.loadComponentById(id, language)
}