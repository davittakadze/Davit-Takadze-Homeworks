package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.mapper.chat.toDomain
import com.example.homeworkstbc.data.remote.api_service.ChatApiService
import com.example.homeworkstbc.data.remote.model.ChatDto
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetChat
import com.example.homeworkstbc.domain.repository.ChatsRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class ChatsRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val apiService: ChatApiService,
) : ChatsRepository {
    override suspend fun getChats(): Flow<Resource<List<GetChat>>> {
        return handleResponse.safeApiCall {
            apiService.getChats()
        }.asResource { it.map(ChatDto::toDomain) }
    }
}