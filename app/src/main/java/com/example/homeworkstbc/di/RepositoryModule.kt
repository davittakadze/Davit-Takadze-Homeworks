package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.observer.NetworkConnectivityObserver
import com.example.homeworkstbc.data.repository.UsersRepositoryImpl
import com.example.homeworkstbc.domain.repository.ConnectivityObserver
import com.example.homeworkstbc.domain.repository.UsersRepository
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
    abstract fun bindUsersRepository(usersRepositoryImpl: UsersRepositoryImpl): UsersRepository

    @Binds
    @Singleton
    abstract fun bindConnectivityObserver(
        networkConnectivityObserver: NetworkConnectivityObserver
    ): ConnectivityObserver
}


