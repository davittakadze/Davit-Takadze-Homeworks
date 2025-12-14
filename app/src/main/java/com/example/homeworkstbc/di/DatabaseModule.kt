package com.example.homeworkstbc.di

import android.content.Context
import androidx.room.Room
import com.example.homeworkstbc.data.source.local.AppDatabase
import com.example.homeworkstbc.data.source.local.MapItemDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "map_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideMapItemDao(appDatabase: AppDatabase): MapItemDao {
        return appDatabase.mapItemDao()
    }
}