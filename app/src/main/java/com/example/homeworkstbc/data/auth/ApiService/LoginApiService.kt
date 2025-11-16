package com.example.homeworkstbc.data.auth.ApiService

import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.LogInResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface LoginApiService {
    @POST("login")
    suspend fun logIn(
        @Body request: AuthRequestDto
    ) : Response<LogInResponseDto>
}