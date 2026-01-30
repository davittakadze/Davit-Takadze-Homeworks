package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.repository.post.PostRepositoryImpl
import com.example.homeworkstbc.data.repository.story.StoryRepositoryImpl
import com.example.homeworkstbc.domain.repository.post.PostRepository
import com.example.homeworkstbc.domain.repository.story.StoryRepository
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
    abstract fun bindStoryRepository(storyRepositoryImpl: StoryRepositoryImpl): StoryRepository

    @Binds
    @Singleton
    abstract fun bindPostRepository(postRepositoryImpl: PostRepositoryImpl): PostRepository
}