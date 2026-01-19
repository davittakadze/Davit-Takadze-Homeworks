package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.model.product.ProductDto
import retrofit2.Response
import retrofit2.http.GET

interface ProductApiService {
    @GET("98deef24-964c-436c-a5d3-4d1d428b8ae9")
    suspend fun getProducts(): Response<List<ProductDto>>
}