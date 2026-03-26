package com.teils.common.sdui.di

import com.teils.common.sdui.data.repository.SDUIRepositoryImpl
import com.teils.common.sdui.data.source.remote.sdui.SDUIService
import com.teils.common.sdui.domain.repository.SDUIRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CommonSDUIModule {

    @Provides
    @Singleton
    fun provideSDUIService(httpClient: HttpClient) = SDUIService(httpClient)

    @Provides
    @Singleton
    fun provideSDUIRepository(sduiService: SDUIService): SDUIRepository =
        SDUIRepositoryImpl(sduiService)
}