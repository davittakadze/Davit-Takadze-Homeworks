package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetProduct
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProducts(): Flow<Resource<List<GetProduct>>>
}