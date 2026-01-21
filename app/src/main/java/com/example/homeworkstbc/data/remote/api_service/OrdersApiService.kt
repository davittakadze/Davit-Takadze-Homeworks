package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.model.OrderDto
import retrofit2.Response
import retrofit2.http.GET

interface OrdersApiService {
    @GET("cd226cf3-21d2-47a3-b6bf-25dbafd6a297")
    suspend fun getOrders(): Response<List<OrderDto>>
}