package com.example.homeworkstbc.data.remote.apiService

import com.example.homeworkstbc.data.remote.model.AuthRequestDto
import com.example.homeworkstbc.data.remote.model.RegisterResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterApiService {
    @POST("register")
    suspend fun register(
        @Body request: AuthRequestDto
    ) : Response<RegisterResponseDto>
}