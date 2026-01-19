package com.example.homeworkstbc.data.mapper.auth

import com.example.homeworkstbc.data.remote.model.auth.AuthDto
import com.example.homeworkstbc.domain.model.GetToken

fun AuthDto.toDomain() = GetToken(token = token)