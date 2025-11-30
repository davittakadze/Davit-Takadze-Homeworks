package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.AccountRepositoryImpl
import com.example.homeworkstbc.data.repository.HomeRepositoryImpl
import com.example.homeworkstbc.data.repository.LogInRepositoryImpl
import com.example.homeworkstbc.data.repository.RegisterRepositoryImpl
import com.example.homeworkstbc.data.repository.SplashRepositoryImpl
import com.example.homeworkstbc.domain.repository.AccountRepository
import com.example.homeworkstbc.domain.repository.HomeRepository
import com.example.homeworkstbc.domain.repository.LogInRepository
import com.example.homeworkstbc.domain.repository.RegisterRepository
import com.example.homeworkstbc.domain.repository.SplashRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAccountRepository(impl: AccountRepositoryImpl): AccountRepository

    @Binds
    @Singleton
    abstract fun bindHomeRepository(impl: HomeRepositoryImpl): HomeRepository

    @Binds
    @Singleton
    abstract fun bindLoginRepository(impl: LogInRepositoryImpl): LogInRepository

    @Binds
    @Singleton
    abstract fun bindRegisterRepository(impl: RegisterRepositoryImpl): RegisterRepository

    @Binds
    @Singleton
    abstract fun bindSplashRepository(impl: SplashRepositoryImpl): SplashRepository
}