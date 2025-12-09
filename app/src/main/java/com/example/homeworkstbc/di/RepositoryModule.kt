package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.PostRepositoryImpl
import com.example.homeworkstbc.data.repository.StoryRepositoryImpl
import com.example.homeworkstbc.domain.repository.PostRepository
import com.example.homeworkstbc.domain.repository.StoryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindStoryRepository(storyRepositoryImpl: StoryRepositoryImpl): StoryRepository

    @Binds
    abstract fun bindPostRepository(postRepositoryImpl: PostRepositoryImpl): PostRepository
}