package com.example.homeworkstbc.presentation.screen.register

sealed class RegisterEvent {
    data class EmailChanged(val value: String) : RegisterEvent()
    data class PasswordChanged(val value: String) : RegisterEvent()
    object NextClicked : RegisterEvent()
}