package com.example.homeworkstbc.data.repository.product

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.mapper.product.toDomain
import com.example.homeworkstbc.data.remote.api_service.ProductApiService
import com.example.homeworkstbc.data.remote.model.product.ProductDto
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetProduct
import com.example.homeworkstbc.domain.repository.ProductRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class ProductRepositoryImpl @Inject constructor(
    private val productApiService: ProductApiService,
    private val handleResponse: HandleResponse
) : ProductRepository{
    override suspend fun getProducts(): Flow<Resource<List<GetProduct>>> {
        return handleResponse.safeApiCall {
            productApiService.getProducts()
        }.asResource { it.map(ProductDto::toDomain) }
    }
}