package com.example.homeworkstbc.presentation.screen.register

data class RegisterState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)