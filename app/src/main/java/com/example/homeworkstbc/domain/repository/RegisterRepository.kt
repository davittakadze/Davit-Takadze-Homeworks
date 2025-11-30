package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.RegisterResponseDto
import com.example.homeworkstbc.domain.Resource
import com.example.homeworkstbc.domain.model.RegisterResult
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    fun registerUser(email: String, password: String): Flow<Resource<RegisterResult>>
}