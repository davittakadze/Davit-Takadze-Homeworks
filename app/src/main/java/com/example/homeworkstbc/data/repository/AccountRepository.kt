package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.data_store_module.SessionManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AccountRepository @Inject constructor(private val sessionManager: SessionManager) {
    fun getEmailFlow() : Flow<String?> {
        return sessionManager.getEmail()
    }

    suspend fun clearSession() {
        sessionManager.clearSession()
    }
}