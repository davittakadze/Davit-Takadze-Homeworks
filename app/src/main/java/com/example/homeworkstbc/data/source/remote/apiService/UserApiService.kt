package com.example.homeworkstbc.data.source.remote.apiService

import com.example.homeworkstbc.data.source.remote.model.UserDto
import retrofit2.Response
import retrofit2.http.GET

interface UserApiService {
    @GET("3668d139-e182-4fe2-b909-6259524117cb")
    suspend fun getUsers(): Response<List<UserDto>>
}
