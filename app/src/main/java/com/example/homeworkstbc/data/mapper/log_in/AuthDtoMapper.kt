package com.example.homeworkstbc.data.mapper.log_in

import com.example.homeworkstbc.data.remote.model.AuthDto
import com.example.homeworkstbc.domain.model.GetToken

fun AuthDto.toDomain() = GetToken(token = token)