package com.teils.common.ai.di

import com.teils.common.ai.data.repository.AiRepositoryImpl
import com.teils.common.ai.data.source.remote.yandexcloudai.YandexCloudAiApi
import com.teils.common.ai.data.source.remote.yandexcloudauth.YandexCloudAuthApi
import com.teils.common.ai.domain.repository.AiRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CommonAiModule {

    @Provides
    @Singleton
    fun providesYandexCloudAuthApi(httpClient: HttpClient) = YandexCloudAuthApi(httpClient)

    @Provides
    @Singleton
    fun providesYandexCloudAiApi(httpClient: HttpClient) = YandexCloudAiApi(httpClient)

    @Provides
    @Singleton
    fun providesAiRepository(
        yandexCloudAuthApi: YandexCloudAuthApi,
        yandexCloudAiApi: YandexCloudAiApi
    ): AiRepository = AiRepositoryImpl(yandexCloudAuthApi, yandexCloudAiApi)
}