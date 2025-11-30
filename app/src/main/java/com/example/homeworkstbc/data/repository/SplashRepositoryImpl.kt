package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.data_store_module.SessionKeys
import com.example.homeworkstbc.data.data_store_module.SessionManager
import com.example.homeworkstbc.domain.repository.SplashRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class SplashRepositoryImpl @Inject constructor(val sessionManager: SessionManager):
    SplashRepository {
    override suspend fun isUserAuthorized() : Boolean {
        val token = sessionManager.get(SessionKeys.AUTH_TOKEN).first()

        return !token.isNullOrEmpty()
    }
}