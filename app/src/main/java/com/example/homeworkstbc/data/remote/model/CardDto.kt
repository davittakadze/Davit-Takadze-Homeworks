package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CardDto(
    val location: String,
    @SerialName("altitude_m")
    val altitudeMeters: Int,
    val title: String,
    val image: String,
    val stars: Int
)