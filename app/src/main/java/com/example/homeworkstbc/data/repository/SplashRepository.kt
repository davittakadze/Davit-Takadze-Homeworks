package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.data_store_module.SessionManager
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class SplashRepository @Inject constructor(val sessionManager: SessionManager) {
    suspend fun isUserAuthorized() : Boolean {
        val token = sessionManager.getToken().first()

        return !token.isNullOrEmpty()
    }
}