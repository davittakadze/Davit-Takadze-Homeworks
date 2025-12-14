package com.example.homeworkstbc.data.source.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class MapItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String?
)