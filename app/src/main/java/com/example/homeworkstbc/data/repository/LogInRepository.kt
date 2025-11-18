package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.data.auth.ApiService.LoginApiService
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.LogInResponseDto
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.common.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class LogInRepository(
    private val loginApiService: LoginApiService,
    private val tokenManager: TokenManager
) {

    fun logIn(request: AuthRequestDto): Flow<Resource<LogInResponseDto>> = flow {
        emit(Resource.Loader(isLoading = true))

        val result = safeApiCall {
            loginApiService.logIn(request)
        }
        emit(result)

    }.flowOn(Dispatchers.IO)

    suspend fun saveSession(token: String, email: String) {
        tokenManager.saveToken(token)
        tokenManager.saveEmail(email)
    }
}