package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.TokenManager
import kotlinx.coroutines.flow.Flow

class AccountRepository(private val tokenManager: TokenManager) {
    fun getEmailFlow() : Flow<String?> {
        return tokenManager.getEmail()
    }

    suspend fun clearSession() {
        tokenManager.clearSession()
    }
}