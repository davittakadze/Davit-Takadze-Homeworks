package com.example.homeworkstbc.data.auth

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface ApiService {
    @POST("api/login")
    suspend fun login(
        @Body request: AuthRequestDto
    ): Response<LoginResponseDto>

    @POST("api/register")
    suspend fun register(
        @Body request: AuthRequestDto
    ): Response<RegisterResponseDto>
}