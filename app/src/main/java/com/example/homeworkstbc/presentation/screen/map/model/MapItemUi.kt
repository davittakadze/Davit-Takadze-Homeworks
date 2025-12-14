package com.example.homeworkstbc.presentation.screen.map.model

data class MapItemUi(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String?
)