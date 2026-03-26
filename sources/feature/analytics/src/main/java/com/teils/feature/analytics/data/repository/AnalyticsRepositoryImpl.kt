package com.teils.feature.analytics.data.repository

import com.teils.feature.analytics.data.source.remote.keyrate.KeyRateApi
import com.teils.feature.analytics.domain.repository.AnalyticsRepository
import javax.inject.Inject

internal class AnalyticsRepositoryImpl @Inject constructor(
    private val keyRateApi: KeyRateApi,
) : AnalyticsRepository {

    override suspend fun getKeyRate(): Result<Float> =
        keyRateApi.getKeyRate().map { it.rate.toFloat() }
}