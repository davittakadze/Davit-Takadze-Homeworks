package com.example.homeworkstbc.presentation.screen.cards

sealed interface CardsEvent {
    data object FetchCards : CardsEvent
}