package com.teils.common.loans.data.source.assets.loans

import android.content.Context
import com.teils.common.loans.data.source.assets.loans.dto.LoansAssetDto
import kotlinx.serialization.json.Json
import javax.inject.Inject

internal class LoansAsset @Inject constructor(private val context: Context) {

    companion object {
        private const val ASSET_NAME = "loans.json"
    }

    fun getLoans(): Result<List<LoansAssetDto>> =
        runCatching {
            Json.decodeFromString(
                context.assets.open(ASSET_NAME)
                    .bufferedReader()
                    .use { it.readText() }
            )
        }
}