package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.auth.ApiService.LoginApiService
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.LogInResponseDto
import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.data_store_module.SessionManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogInRepository @Inject constructor(
    private val loginApiService: LoginApiService,
    private val sessionManager: SessionManager,
    private val handleRepository: HandleResponse
) {
    fun logIn(request: AuthRequestDto): Flow<Resource<LogInResponseDto>> {
        val result = handleRepository.safeApiCall {
            loginApiService.logIn(request)
        }
        return result
    }

    suspend fun saveSession(token: String, email: String) {
        sessionManager.saveToken(token)
        sessionManager.saveEmail(email)
    }
}