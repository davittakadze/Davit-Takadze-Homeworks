package com.example.homeworkstbc.presentation.screen.home

import com.example.homeworkstbc.presentation.screen.home.user.UserModel

data class HomeState(
    val loader: Boolean = false,
    val users: List<UserModel>? = null,
)
