package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetCategory
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    suspend fun getCategories(): Flow<Resource<List<GetCategory>>>
}