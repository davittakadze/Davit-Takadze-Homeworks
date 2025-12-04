package com.example.homeworkstbc.presentation.screen.home.user

data class UserModel(
    val id: Int,
    val fullName: String,
    val email: String,
    val profileImageUrl: String?,
    val activationStatus: Int,
    val lastActiveDesc: String
)