package com.example.homeworkstbc.presentation.screen.log_in

sealed interface LoginSideEffect {
    data class ShowError(val message: String) : LoginSideEffect
    data object NavigateToAcc : LoginSideEffect
}