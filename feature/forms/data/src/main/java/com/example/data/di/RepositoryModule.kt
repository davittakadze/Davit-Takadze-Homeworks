package com.example.data.di

import com.example.data.repository.FormFieldsRepositoryImpl
import com.example.domain.repository.FormFieldsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindFieldsRepository(
        fieldsRepositoryImpl: FormFieldsRepositoryImpl
    ): FormFieldsRepository
}