package com.teils.feature.analytics.di

import com.teils.feature.analytics.data.repository.AnalyticsRepositoryImpl
import com.teils.feature.analytics.data.source.remote.keyrate.KeyRateApi
import com.teils.feature.analytics.domain.loangrades.LoanGradesUseCase
import com.teils.feature.analytics.domain.loangrades.LoanGradesUseCaseImpl
import com.teils.feature.analytics.domain.repository.AnalyticsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object FeatureAnalyticsModule {

    @Provides
    @Singleton
    fun provideKeyRateRemoteDataSource(httpClient: HttpClient) = KeyRateApi(httpClient)

    @Provides
    @Singleton
    fun provideAnalyticsRepository(
        keyRateApi: KeyRateApi
    ): AnalyticsRepository = AnalyticsRepositoryImpl(keyRateApi)

    @Provides
    @Singleton
    fun provideLoanGradesUseCase(): LoanGradesUseCase = LoanGradesUseCaseImpl()
}