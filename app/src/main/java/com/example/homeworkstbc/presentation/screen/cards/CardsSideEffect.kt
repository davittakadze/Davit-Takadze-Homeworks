package com.example.homeworkstbc.presentation.screen.cards

sealed interface CardsSideEffect {
    data class ShowSnackBar(val message: String) : CardsSideEffect
}