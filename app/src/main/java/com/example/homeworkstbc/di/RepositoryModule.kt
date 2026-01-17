package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.log_in.LogInRepositoryImpl
import com.example.homeworkstbc.data.repository.register.RegisterRepositoryImpl
import com.example.homeworkstbc.domain.repository.LogInRepository
import com.example.homeworkstbc.domain.repository.RegisterRepository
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
    abstract fun bindLoginRepository(impl: LogInRepositoryImpl): LogInRepository

    @Binds
    @Singleton
    abstract fun bindRegisterRepository(impl: RegisterRepositoryImpl): RegisterRepository

}