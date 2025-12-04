package com.example.homeworkstbc.presentation.screen.home

sealed class HomeSideEffect {
    data class ShowError(val error: String): HomeSideEffect()
    data class ShowNetworkError(val status: ActiveEnum): HomeSideEffect()
}