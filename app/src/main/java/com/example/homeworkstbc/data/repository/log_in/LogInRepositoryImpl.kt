package com.example.homeworkstbc.data.repository.log_in

import com.example.homeworkstbc.data.remote.apiService.LoginApiService
import com.example.homeworkstbc.data.remote.model.AuthRequestDto
import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.asResource
import com.example.homeworkstbc.data.repository.session.SessionRepositoryImpl
import com.example.homeworkstbc.domain.data_store_module.SessionKeys
import com.example.homeworkstbc.domain.model.LoginResult
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.repository.log_in.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogInRepositoryImpl @Inject constructor(
    private val loginApiService: LoginApiService,
    private val sessionManager: SessionRepositoryImpl,
    private val handleResponse: HandleResponse
) : LogInRepository {
    override fun logIn(email: String, password: String): Flow<Resource<LoginResult>> {
        val result = handleResponse.safeApiCall {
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