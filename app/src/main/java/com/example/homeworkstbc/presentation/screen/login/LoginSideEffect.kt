package com.example.homeworkstbc.presentation.screen.login

import com.example.homeworkstbc.presentation.common.StringEnum

sealed class LoginSideEffect {
    object NavigateToHome : LoginSideEffect()
    data class ShowSnackbar(val message: StringEnum) : LoginSideEffect()
}