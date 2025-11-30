package com.example.homeworkstbc.presentation.screen.sign_up

import com.example.homeworkstbc.presentation.screen.log_in.LoginSideEffect

sealed interface RegisterSideEffect {
    data class ShowError(val message: Int) : RegisterSideEffect
    data class ShowResourceError(val message: String) : RegisterSideEffect
    object NavigateToLogin : RegisterSideEffect
}