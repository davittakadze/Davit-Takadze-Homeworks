package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetOrder
import kotlinx.coroutines.flow.Flow

interface OrdersRepository {
    suspend fun getOrders() : Flow<Resource<List<GetOrder>>>
}