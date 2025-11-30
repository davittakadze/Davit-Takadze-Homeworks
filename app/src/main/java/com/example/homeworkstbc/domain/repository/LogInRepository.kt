package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.domain.Resource
import com.example.homeworkstbc.domain.model.LoginResult
import kotlinx.coroutines.flow.Flow

interface LogInRepository {
    fun logIn(email: String, password: String): Flow<Resource<LoginResult>>

    suspend fun saveSession(token: String, email: String)
}