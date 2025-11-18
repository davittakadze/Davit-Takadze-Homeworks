package com.example.homeworkstbc.presentation.screen.log_in

sealed class LoginEvent {
    data class LogIn(val email: String, val password: String, val checkBoxIsChecked: Boolean) : LoginEvent()
}