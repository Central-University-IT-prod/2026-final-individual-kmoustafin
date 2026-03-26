package com.teils.common.currency.di

import com.teils.common.currency.data.repository.CurrencyConverterRepositoryImpl
import com.teils.common.currency.data.source.remote.currencyconverter.CurrencyConverterApi
import com.teils.common.currency.domain.repository.CurrencyConverterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CommonCurrencyModule {

    @Provides
    @Singleton
    fun provideCurrencyConvertorApi(httpClient: HttpClient) = CurrencyConverterApi(httpClient)

    @Provides
    @Singleton
    fun provideCurrencyConvertorRepository(
        currencyConverterApi: CurrencyConverterApi,
    ): CurrencyConverterRepository = CurrencyConverterRepositoryImpl(currencyConverterApi)
}