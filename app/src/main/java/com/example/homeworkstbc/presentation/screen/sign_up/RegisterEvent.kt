package com.example.homeworkstbc.presentation.screen.sign_up

sealed class RegisterEvent {
    data class RegisterUser(val email: String, val password: String, val repeatPassword: String) :
        RegisterEvent()
}