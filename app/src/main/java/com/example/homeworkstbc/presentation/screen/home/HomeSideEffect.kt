package com.example.homeworkstbc.presentation.screen.home

sealed interface HomeSideEffect {
    data class ShowError(val message: String) : HomeSideEffect
}