package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.source.local.UserEntity
import com.example.homeworkstbc.domain.model.GetUser

fun UserEntity.toDomainFromEntity(): GetUser {
    return GetUser(
        id = id,
        fullName = fullName,
        email = email,
        profileImageUrl = profileImageUrl,
        activationStatus = activationStatus,
        lastActiveDesc = lastActiveDesc
    )
}
