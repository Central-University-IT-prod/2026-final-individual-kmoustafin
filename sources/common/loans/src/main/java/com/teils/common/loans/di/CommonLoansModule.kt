package com.teils.common.loans.di

import android.content.Context
import com.teils.common.loans.data.repository.LoansRepositoryImpl
import com.teils.common.loans.data.source.assets.loans.LoansAsset
import com.teils.common.loans.domain.repository.LoansRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CommonLoansModule {

    @Provides
    @Singleton
    fun provideLoansAsset(@ApplicationContext context: Context) = LoansAsset(context)

    @Provides
    @Singleton
    fun provideLoansProvider(
        @ApplicationContext context: Context,
        loansAsset: LoansAsset
    ): LoansRepository = LoansRepositoryImpl(context, loansAsset)
}