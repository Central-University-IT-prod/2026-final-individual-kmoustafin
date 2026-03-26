package com.teils.feature.analytics.domain.repository

internal interface AnalyticsRepository {
    suspend fun getKeyRate(): Result<Float>
}