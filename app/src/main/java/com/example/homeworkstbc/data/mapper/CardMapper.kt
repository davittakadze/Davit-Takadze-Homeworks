package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.remote.model.CardDto
import com.example.homeworkstbc.domain.model.GetCard

fun CardDto.toDomain() = GetCard (
    id = id,
    title = title,
    location = location,
    number = number,
    photo = photo,
    price = price,
    stars = stars
)