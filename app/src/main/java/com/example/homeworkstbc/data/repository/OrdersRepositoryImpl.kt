package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.order.toDomain
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.remote.api_service.OrdersApiService
import com.example.homeworkstbc.data.remote.model.OrderDto
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetOrder
import com.example.homeworkstbc.domain.repository.OrdersRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class OrdersRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val apiService: OrdersApiService,
) : OrdersRepository {
    override suspend fun getOrders(): Flow<Resource<List<GetOrder>>> {
        return handleResponse.safeApiCall {
            apiService.getOrders()
        }.asResource { it.map(OrderDto::toDomain) }
    }
}