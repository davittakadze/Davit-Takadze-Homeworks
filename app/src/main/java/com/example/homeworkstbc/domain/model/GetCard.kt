package com.example.homeworkstbc.domain.model

data class GetCard(
    val id: Int,
    val title: String,
    val location: String,
    val number: String,
    val photo: String,
    val price: Int,
    val stars: Int
)