package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.model.ChatDto
import retrofit2.Response
import retrofit2.http.GET

interface ChatApiService {
    @GET("cdf2b08e-4e44-42ca-ad72-5c1eb815935e")
    suspend fun getChats(): Response<List<ChatDto>>
}