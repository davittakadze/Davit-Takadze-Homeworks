package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.data_store_module.TokenManager
import com.example.homeworkstbc.data.auth.ApiService.LoginApiService
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.LogInResponseDto
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.common.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class LogInRepository @Inject constructor(
    private val loginApiService: LoginApiService,
    private val tokenManager: TokenManager
) {
    fun logIn(request: AuthRequestDto): Flow<Resource<LogInResponseDto>> {
        val result = safeApiCall {
            loginApiService.logIn(request)
        }
        return result
    }

    suspend fun saveSession(token: String, email: String) {
        tokenManager.saveToken(token)
        tokenManager.saveEmail(email)
    }
}