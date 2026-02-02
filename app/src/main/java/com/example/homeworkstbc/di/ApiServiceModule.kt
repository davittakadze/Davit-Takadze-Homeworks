package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.remote.api_service.FormFieldsApiService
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
    fun provideFormFieldsApiService(retrofit: Retrofit): FormFieldsApiService {
        return retrofit.create(FormFieldsApiService::class.java)
    }
}