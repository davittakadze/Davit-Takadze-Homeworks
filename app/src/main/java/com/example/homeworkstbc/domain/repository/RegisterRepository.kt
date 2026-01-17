package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.model.GetToken
import com.example.homeworkstbc.domain.common.Resource
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    suspend fun register(email: String, password: String) : Flow<Resource<GetToken>>
}