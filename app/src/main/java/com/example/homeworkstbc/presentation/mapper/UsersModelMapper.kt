package com.example.homeworkstbc.presentation.mapper

import com.example.homeworkstbc.domain.model.GetUser
import com.example.homeworkstbc.presentation.screen.home.user.UserModel

fun GetUser.toPresentation(): UserModel {
    return UserModel(
        id = id,
        fullName = fullName,
        email = email,
        profileImageUrl = profileImageUrl,
        activationStatus = activationStatus,
        lastActiveDesc = lastActiveDesc
    )
}