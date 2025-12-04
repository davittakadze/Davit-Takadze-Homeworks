package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.source.remote.model.UserDto
import com.example.homeworkstbc.domain.model.GetUser

fun UserDto.toDomain() : GetUser {
    return GetUser(
        id = id,
        fullName = fullName,
        email = email,
        profileImageUrl = profileImageUrl,
        activationStatus = activationStatus,
        lastActiveDesc = lastActiveDesc
    )
}