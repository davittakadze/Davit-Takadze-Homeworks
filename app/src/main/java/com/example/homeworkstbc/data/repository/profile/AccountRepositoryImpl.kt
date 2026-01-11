package com.example.homeworkstbc.data.repository.profile

import com.example.homeworkstbc.data.repository.session.SessionRepositoryImpl
import com.example.homeworkstbc.domain.data_store_module.SessionKeys
import com.example.homeworkstbc.domain.repository.profile.AccountRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(private val sessionManager: SessionRepositoryImpl) :
    AccountRepository {
    override fun getEmail() : Flow<String?> {
        return sessionManager.get(SessionKeys.USER_EMAIL)
    }

    override suspend fun clearSession() {
        sessionManager.clearSession()
    }
}