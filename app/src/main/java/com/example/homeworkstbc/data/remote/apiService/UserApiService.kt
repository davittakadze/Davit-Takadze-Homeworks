package com.example.homeworkstbc.data.remote.apiService

import com.example.homeworkstbc.data.remote.model.UsersDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface UserApiService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int
    ): Response<UsersDto>
}

