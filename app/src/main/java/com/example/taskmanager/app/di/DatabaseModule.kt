package com.example.taskmanager.app.di

import android.content.Context
import androidx.room.Room
import com.example.taskmanager.core.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {

        return Room.databaseBuilder<AppDatabase>(
            context,
            AppDatabase::class.java,
            "task_db"
        ).build()
    }
}