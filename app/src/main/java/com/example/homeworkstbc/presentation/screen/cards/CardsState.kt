package com.example.homeworkstbc.presentation.screen.cards

import com.example.homeworkstbc.domain.model.Card

data class CardsState(
    val isLoading: Boolean = false,
    val cards: List<Card> = emptyList()
)