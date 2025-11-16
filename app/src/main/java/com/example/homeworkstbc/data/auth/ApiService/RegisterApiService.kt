package com.example.homeworkstbc.data.auth.ApiService

import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.RegisterResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterApiService {
    @POST("register")
    suspend fun register(
        @Body request: AuthRequestDto
    ) : Response<RegisterResponseDto>
}