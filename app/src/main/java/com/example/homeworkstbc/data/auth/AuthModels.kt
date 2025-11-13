package com.example.homeworkstbc.data.auth

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequestDto(
    val email: String,
    val password: String
)

@Serializable
data class LoginResponseDto(
    val token: String
)

@Serializable
data class RegisterResponseDto(
    val token: String
)

@Serializable
data class ErrorResponseDto(
    val error: String
)