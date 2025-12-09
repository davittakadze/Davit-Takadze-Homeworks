package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.remote.apiService.PostApiService
import com.example.homeworkstbc.data.remote.apiService.StoryApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiServiceModule {

    @Provides
    @Singleton
    fun provideStoryApiService(retrofit: Retrofit) : StoryApiService {
        return retrofit.create(StoryApiService::class.java)
    }

    @Provides
    @Singleton
    fun providePostApiService(retrofit: Retrofit) : PostApiService {
        return retrofit.create(PostApiService::class.java)
    }
}