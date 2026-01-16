package com.example.homeworkstbc.presentation.screen.register

import com.example.homeworkstbc.presentation.common.StringEnum

sealed class RegisterSideEffect {
    object NavigateToUserName : RegisterSideEffect()
    data class ShowSnackbar(val message: StringEnum) : RegisterSideEffect()
}