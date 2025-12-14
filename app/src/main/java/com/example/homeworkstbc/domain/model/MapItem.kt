package com.example.homeworkstbc.domain.model

data class MapItem(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String?,
)