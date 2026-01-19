package com.example.homeworkstbc.presentation.screen.home

sealed interface HomeSideEffect {
    data class ShowSnack(val message: String) : HomeSideEffect
}

