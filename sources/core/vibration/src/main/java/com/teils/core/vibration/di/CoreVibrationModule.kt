package com.teils.core.vibration.di

import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.core.vibration.presentation.ProdVibratorImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CoreVibrationModule {

    @Suppress("unused")
    @Binds
    @Singleton
    abstract fun bindProdVibrator(impl: ProdVibratorImpl): ProdVibrator
}