package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.model.CardDto
import retrofit2.Response
import retrofit2.http.GET

interface CardsApiService {
    @GET("cards")
    suspend fun getCards(): Response<List<CardDto>>
}