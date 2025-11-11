package com.example.homeworkstbc.network

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(
    val email: String,
    val password: String
)

@Serializable
data class LoginResponse(
    val token: String
)

@Serializable
data class RegisterResponse(
    val id: Int,
    val token: String
)

@Serializable
data class ErrorResponse(
    val error: String
)