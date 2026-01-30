package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.model.PostDto
import retrofit2.Response
import retrofit2.http.GET

interface PostApiService {
    @GET("6116c420-1dc0-4e12-b442-6e72350ed604")
    suspend fun getPosts(): Response<List<PostDto>>
}
