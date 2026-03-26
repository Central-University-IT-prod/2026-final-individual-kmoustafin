package com.teils.core.database.di

import android.content.Context
import androidx.room.Room
import com.teils.core.database.DatabaseConfig
import com.teils.core.database.data.source.local.room.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CoreDatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            DatabaseConfig.DATABASE_NAME
        ).build()

    @Provides
    @Singleton
    fun provideOrdersDao(appDatabase: AppDatabase) = appDatabase.ordersDao()
}