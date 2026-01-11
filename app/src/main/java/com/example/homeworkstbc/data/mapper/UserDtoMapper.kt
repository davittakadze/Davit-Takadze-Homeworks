package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.remote.model.UsersDto
import com.example.homeworkstbc.domain.model.GetUsers

fun UsersDto.UserModelDto.toDomain(): GetUsers.GetUser {
    return GetUsers.GetUser(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        avatar = avatar
    )
}