package com.example.homeworkstbc.domain.repository.register

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.RegisterResult
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    fun registerUser(email: String, password: String): Flow<Resource<RegisterResult>>
}