package com.example.homeworkstbc.data.repository.story

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.mapper.story.toDomain
import com.example.homeworkstbc.data.remote.api_service.StoryApiService
import com.example.homeworkstbc.data.remote.model.StoryDto
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.domain.repository.story.StoryRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class StoryRepositoryImpl @Inject constructor(
    private val storyApiService: StoryApiService,
    private val handleResponse: HandleResponse
) : StoryRepository {
    override fun getStories(): Flow<Resource<List<GetStory>>> {
        return handleResponse.safeApiCall {
            storyApiService.getStories()
        }.asResource { it.map(StoryDto::toDomain) }
    }
}