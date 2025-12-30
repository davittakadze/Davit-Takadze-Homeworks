package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.common.asResource
import com.example.homeworkstbc.data.mapper.flatten
import com.example.homeworkstbc.data.remote.api_service.CategoriesApiService
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.Category
import com.example.homeworkstbc.domain.repository.CategoryRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class CategoryRepositoryImpl @Inject constructor(
    private val apiService: CategoriesApiService,
    private val handleResponse: HandleResponse,
) : CategoryRepository {
    override suspend fun getCategories(): Flow<Resource<List<Category>>> {
        return handleResponse.safeApiCall {
            apiService.getCategories()
        }.asResource {
            it.flatten()
        }
    }
}