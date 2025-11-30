package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.auth.apiService.LoginApiService
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.domain.Resource
import com.example.homeworkstbc.data.data_store_module.SessionKeys
import com.example.homeworkstbc.data.data_store_module.SessionManager
import com.example.homeworkstbc.data.extension.asResource
import com.example.homeworkstbc.domain.model.LoginResult
import com.example.homeworkstbc.domain.repository.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogInRepositoryImpl @Inject constructor(
    private val loginApiService: LoginApiService,
    private val sessionManager: SessionManager,
    private val handleRepository: HandleResponse
) : LogInRepository {
    override fun logIn(email: String, password: String): Flow<Resource<LoginResult>> {
        val result = handleRepository.safeApiCall {
            loginApiService.logIn(AuthRequestDto(email, password))
        }.asResource { responseDto ->
            LoginResult(token = responseDto.token)
        }
        return result
    }

    override suspend fun saveSession(token: String, email: String) {
        sessionManager.save(SessionKeys.AUTH_TOKEN, token)
        sessionManager.save(SessionKeys.USER_EMAIL, email)
    }
}