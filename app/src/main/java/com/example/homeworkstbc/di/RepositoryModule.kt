package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.OrdersRepositoryImpl
import com.example.homeworkstbc.domain.repository.OrdersRepository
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
    abstract fun bindOrdersRepository(ordersRepositoryImpl: OrdersRepositoryImpl): OrdersRepository

}

