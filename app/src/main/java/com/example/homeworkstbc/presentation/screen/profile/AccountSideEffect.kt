package com.example.homeworkstbc.presentation.screen.profile

sealed interface AccountSideEffect {
    data object NavigateToLogin : AccountSideEffect
}