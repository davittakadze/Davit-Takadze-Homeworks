package com.example.homeworkstbc.presentation.screen.cards

sealed class CardsEvent {
    data object GetCards : CardsEvent()
}