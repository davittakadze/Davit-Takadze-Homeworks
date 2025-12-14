package com.example.homeworkstbc.data.source.remote.apiService

import com.example.homeworkstbc.data.source.remote.model.MapItemDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("/v1/d7c6d734-6080-4045-a196-7da16339b6d7")
    suspend fun getMapData(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double
    ): List<MapItemDto>
}