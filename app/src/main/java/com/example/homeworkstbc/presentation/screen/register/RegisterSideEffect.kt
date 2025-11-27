package com.example.homeworkstbc.presentation.screen.register

import com.example.homeworkstbc.data.UserData

sealed class RegisterSideEffect {
    data object SaveData : RegisterSideEffect()
    data class ReadData(val userData: UserData) : RegisterSideEffect()
    data class ShowError(val message: Int) : RegisterSideEffect()
    data object ClearData : RegisterSideEffect()
}