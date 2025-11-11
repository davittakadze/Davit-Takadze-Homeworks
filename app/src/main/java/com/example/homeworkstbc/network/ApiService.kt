package com.example.homeworkstbc.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface ApiService {
    @POST("api/login")
    suspend fun login(
        @Body request: AuthRequest
    ): Response<LoginResponse>

    @POST("api/register")
    suspend fun register(
        @Body request: AuthRequest
    ): Response<RegisterResponse>
}