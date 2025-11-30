package com.example.homeworkstbc.presentation.screen.home.mapper

import com.example.homeworkstbc.domain.model.GetUsers
import com.example.homeworkstbc.presentation.screen.home.user.UserModel

fun GetUsers.GetUser.toPresentation(): UserModel {
    return UserModel(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        avatar = avatar
    )
}