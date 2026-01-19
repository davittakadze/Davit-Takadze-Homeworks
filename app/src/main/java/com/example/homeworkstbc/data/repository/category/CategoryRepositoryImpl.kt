package com.example.homeworkstbc.data.repository.category

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.mapper.product.toDomain
import com.example.homeworkstbc.data.remote.api_service.CategoryApiService
import com.example.homeworkstbc.data.remote.model.product.CategoryDto
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetCategory
import com.example.homeworkstbc.domain.repository.CategoryRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class CategoryRepositoryImpl @Inject constructor(
    private val categoryApiService: CategoryApiService,
    private val handleResponse: HandleResponse
) : CategoryRepository{
    override suspend fun getCategories(): Flow<Resource<List<GetCategory>>> {
        return handleResponse.safeApiCall {
            categoryApiService.getCategories()
        }.asResource { it.map (CategoryDto::toDomain) }
    }
}