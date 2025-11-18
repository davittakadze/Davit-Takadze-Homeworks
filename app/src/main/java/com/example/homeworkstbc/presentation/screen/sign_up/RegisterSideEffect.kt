package com.example.homeworkstbc.presentation.screen.sign_up

sealed class RegisterSideEffect {
    data class ShowError(val message: String) : RegisterSideEffect()
    object NavigateToLogin : RegisterSideEffect()
}