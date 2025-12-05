package com.example.homeworkstbc.domain.model

data class Card(
    val location: String,
    val title: String,
    val imageUrl: String,
    val rating: Int,
    val altitudeMeters: Int
)