package com.example.homeworkstbc.presentation.screen.log_in

sealed interface LoginSideEffect {
    data class ShowError(val message: Int) : LoginSideEffect
    data class ShowResourceError(val message: String) : LoginSideEffect
    data object NavigateToAcc : LoginSideEffect
}