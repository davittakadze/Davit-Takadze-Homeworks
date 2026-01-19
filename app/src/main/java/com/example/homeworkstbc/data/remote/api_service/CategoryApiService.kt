package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.model.product.CategoryDto
import retrofit2.Response
import retrofit2.http.GET

interface CategoryApiService {
    @GET("0ac06882-279e-47b8-89da-0a2d9127d5ef")
    suspend fun getCategories(): Response<List<CategoryDto>>
}