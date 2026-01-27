package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.CardsRepositoryImpl
import com.example.homeworkstbc.domain.repository.CardsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindCardsRepository(
        cardsRepositoryImpl: CardsRepositoryImpl
    ): CardsRepository
}