package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.source.local.UserEntity
import com.example.homeworkstbc.domain.model.GetUser

fun GetUser.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        fullName = fullName,
        email = email,
        profileImageUrl = profileImageUrl,
        activationStatus = activationStatus,
        lastActiveDesc = lastActiveDesc
    )
}