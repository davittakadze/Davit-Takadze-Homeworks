package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class CardDto(
    val id: Int,
    val title: String,
    val location: String,
    val number: String,
    val photo: String,
    val price: Int,
    val stars: Int
)