package com.example.homeworkstbc.presentation.screen.register

sealed class RegisterEvent {
    data class SaveData(val firstName: String, val lastName: String, val email: String) :
        RegisterEvent()

    data object ReadData : RegisterEvent()
    data object ClearData : RegisterEvent()
}