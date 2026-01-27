package com.example.homeworkstbc.presentation.screen.cards.mapper

import com.example.homeworkstbc.domain.model.GetCard
import com.example.homeworkstbc.presentation.screen.cards.model.Card

fun GetCard.toPresentation() = Card(
    id = id,
    title = title,
    location = location,
    number = number,
    photo = photo,
    price = price,
    stars = stars
)