package com.example.homeworkstbc.domain.repository.story

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetStory
import kotlinx.coroutines.flow.Flow

interface StoryRepository {
    fun getStories(): Flow<Resource<List<GetStory>>>
}