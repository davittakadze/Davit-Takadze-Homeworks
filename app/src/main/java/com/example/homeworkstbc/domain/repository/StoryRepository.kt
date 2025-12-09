package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface StoryRepository {
    fun getStories(): Flow<Resource<List<GetStory>>>
}