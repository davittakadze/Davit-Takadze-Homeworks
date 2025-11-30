package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.data_store_module.SessionKeys
import com.example.homeworkstbc.data.data_store_module.SessionManager
import com.example.homeworkstbc.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(private val sessionManager: SessionManager) :
    AccountRepository {
    override fun getEmail() : Flow<String?> {
        return sessionManager.get(SessionKeys.USER_EMAIL)
    }

    override suspend fun clearSession() {
        sessionManager.clearSession()
    }
}