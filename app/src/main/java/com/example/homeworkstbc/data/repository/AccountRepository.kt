package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.data_store_module.TokenManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AccountRepository @Inject constructor(private val tokenManager: TokenManager) {
    fun getEmailFlow() : Flow<String?> {
        return tokenManager.getEmail()
    }

    suspend fun clearSession() {
        tokenManager.clearSession()
    }
}