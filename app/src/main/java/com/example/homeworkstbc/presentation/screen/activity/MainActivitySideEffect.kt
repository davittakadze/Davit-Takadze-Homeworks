package com.example.homeworkstbc.presentation.screen.activity

sealed interface MainActivitySideEffect {
    data class SendToken(val token: String) : MainActivitySideEffect
}