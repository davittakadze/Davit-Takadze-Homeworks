package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.asResource
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.remote.api_service.CardsApiService
import com.example.homeworkstbc.data.remote.model.CardDto
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetCard
import com.example.homeworkstbc.domain.repository.CardsRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class CardsRepositoryImpl @Inject constructor(
    private val apiService: CardsApiService,
    private val handleResponse: HandleResponse,
) : CardsRepository {
    override suspend fun getCards(): Flow<Resource<List<GetCard>>> {
        return handleResponse.safeApiCall {
            apiService.getCards()
        }.asResource { it.map(CardDto::toDomain) }
    }
}