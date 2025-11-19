package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.auth.ApiService.RegisterApiService
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.RegisterResponseDto
import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.common.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterRepository @Inject constructor(
    private val registerApi: RegisterApiService,
    private val handleRepository: HandleResponse
) {
    fun registerUser(request: AuthRequestDto): Flow<Resource<RegisterResponseDto>> {
        val result = handleRepository.safeApiCall {
            registerApi.register(request)
        }
        return result
    }
}