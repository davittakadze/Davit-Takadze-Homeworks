package com.example.homeworkstbc.data.auth

import com.example.homeworkstbc.presentation.screen.contacts.chat.ChatItem
import retrofit2.Response
import retrofit2.http.GET

interface ChatApiService {
    @GET("v1/d7d9436b-21c5-43f7-82f9-2334163351cf")
    suspend fun getChatList(): Response<List<ChatItem>>
}