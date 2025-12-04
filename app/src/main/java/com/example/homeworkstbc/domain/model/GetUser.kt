package com.example.homeworkstbc.domain.model

data class GetUser(
    val id: Int,
    val fullName: String,
    val email: String,
    val profileImageUrl: String?,
    val activationStatus: Int,
    val lastActiveDesc: String
)