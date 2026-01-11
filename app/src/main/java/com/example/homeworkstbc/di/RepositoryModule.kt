package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.profile.AccountRepositoryImpl
import com.example.homeworkstbc.data.repository.home.HomeRepositoryImpl
import com.example.homeworkstbc.data.repository.log_in.LogInRepositoryImpl
import com.example.homeworkstbc.data.repository.notification.NotificationRepositoryImpl
import com.example.homeworkstbc.data.repository.register.RegisterRepositoryImpl
import com.example.homeworkstbc.data.repository.session.SessionRepositoryImpl
import com.example.homeworkstbc.domain.repository.profile.AccountRepository
import com.example.homeworkstbc.domain.repository.home.HomeRepository
import com.example.homeworkstbc.domain.repository.log_in.LogInRepository
import com.example.homeworkstbc.domain.repository.notification.NotificationRepository
import com.example.homeworkstbc.domain.repository.register.RegisterRepository
import com.example.homeworkstbc.domain.repository.session.SessionRepository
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
    abstract fun bindSessionRepository(impl: SessionRepositoryImpl): SessionRepository

    @Binds
    @Singleton
    abstract fun bindNotificationRepository(impl: NotificationRepositoryImpl): NotificationRepository
}