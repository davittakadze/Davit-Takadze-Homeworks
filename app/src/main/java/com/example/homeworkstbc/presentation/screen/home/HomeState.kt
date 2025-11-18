package com.example.homeworkstbc.presentation.screen.home

import com.example.homeworkstbc.presentation.screen.home.user.UserDto

data class HomeState(
    val data: List<UserDto>? = null,
    val loader: Boolean = false
)