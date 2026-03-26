package com.teils.common.suggestions.di

import com.teils.common.suggestions.data.repository.SuggestionsRepositoryImpl
import com.teils.common.suggestions.data.source.remote.suggestionsapi.SuggestionsApi
import com.teils.common.suggestions.domain.repository.SuggestionsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CommonSuggestionsModule {

    @Provides
    @Singleton
    fun provideSuggestionsApi(httpClient: HttpClient) = SuggestionsApi(httpClient)

    @Provides
    @Singleton
    fun provideSuggestionsRepository(
        suggestionsApi: SuggestionsApi
    ): SuggestionsRepository = SuggestionsRepositoryImpl(suggestionsApi)
}