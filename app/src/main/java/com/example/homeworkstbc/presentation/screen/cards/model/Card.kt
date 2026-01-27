package com.example.homeworkstbc.presentation.screen.cards.model

data class Card (
    val id: Int,
    val title: String,
    val location: String,
    val number: String,
    val photo: String,
    val price: Int,
    val stars: Int
)