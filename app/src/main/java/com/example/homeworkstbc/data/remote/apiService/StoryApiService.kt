package com.example.homeworkstbc.data.remote.apiService

import com.example.homeworkstbc.data.remote.model.StoryDto
import retrofit2.Response
import retrofit2.http.GET

interface StoryApiService {
    @GET("0f76d541-3832-4a3c-927a-0593e060d6da")
    suspend fun getStory(): Response<List<StoryDto>>
}
