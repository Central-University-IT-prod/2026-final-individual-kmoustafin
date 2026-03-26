package com.teils.core.file.manager.di

import android.content.Context
import com.teils.core.file.manager.data.source.local.files.FileManager
import com.teils.core.file.manager.data.source.local.files.FileManagerImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CoreFileManagerModule {

    @Provides
    @Singleton
    fun provideFileManager(@ApplicationContext context: Context): FileManager =
        FileManagerImpl(context)
}