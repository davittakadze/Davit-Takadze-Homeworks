package com.example.homeworkstbc.presentation.screen.cards

import com.example.homeworkstbc.presentation.screen.cards.model.Card

data class CardsState(
    val cards: List<Card> = emptyList(),
    val loader: Boolean = false
)