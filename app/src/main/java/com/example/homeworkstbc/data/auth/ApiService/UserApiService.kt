package com.example.homeworkstbc.data.auth.ApiService

import com.example.homeworkstbc.data.auth.model.UserListResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface UserApiService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int
    ): Response<UserListResponseDto>
}