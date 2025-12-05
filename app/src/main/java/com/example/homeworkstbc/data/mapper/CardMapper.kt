package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.remote.model.CardDto
import com.example.homeworkstbc.domain.model.Card

fun CardDto.toDomain(): Card {
    return Card(
        location = location,
        title = title,
        imageUrl = image,
        rating = stars,
        altitudeMeters = altitudeMeters
    )
}