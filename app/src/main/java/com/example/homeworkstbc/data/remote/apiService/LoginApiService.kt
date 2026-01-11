package com.example.homeworkstbc.data.remote.apiService

import com.example.homeworkstbc.data.remote.model.AuthRequestDto
import com.example.homeworkstbc.data.remote.model.LogInResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface LoginApiService {
    @POST("login")
    suspend fun logIn(
        @Body request: AuthRequestDto
    ) : Response<LogInResponseDto>
}