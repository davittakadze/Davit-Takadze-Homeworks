package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.model.StoryDto
import retrofit2.Response
import retrofit2.http.GET

interface StoryApiService {
    @GET("b6c95e23-b634-47cb-a5cd-2a69912c38d8")
    suspend fun getStories(): Response<List<StoryDto>>
}