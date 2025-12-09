package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.asResource
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.remote.apiService.StoryApiService
import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.repository.StoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class StoryRepositoryImpl @Inject constructor(
    private val apiService: StoryApiService,
    private val handleResponse: HandleResponse
) : StoryRepository {

    override fun getStories(): Flow<Resource<List<GetStory>>> {
        val result = handleResponse.safeApiCall {
            apiService.getStory()
        }.asResource { storyDtoLst ->
            storyDtoLst.map { it.toDomain() }
        }
        return result
    }
}