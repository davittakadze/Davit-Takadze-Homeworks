package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.data.source.local.MapItem
import kotlinx.coroutines.flow.Flow

interface MapRepository {
    fun getLocalItems(): Flow<List<MapItem>>
    suspend fun fetchAndCacheItems(latitude: Double?, longitude: Double?)
    suspend fun getLocation(): android.location.Location?
}