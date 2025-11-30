package com.example.homeworkstbc.domain.repository

import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    fun getEmail() : Flow<String?>
    suspend fun clearSession()
}