package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.auth.ApiService.RegisterApiService
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.RegisterResponseDto
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.common.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class RegisterRepository(private val registerApi: RegisterApiService) {

    fun registerUser(request: AuthRequestDto): Flow<Resource<RegisterResponseDto>> = flow {
        emit(Resource.Loader(isLoading = true))

        val result = safeApiCall {
            registerApi.register(request)
        }
        emit(result)

    }.flowOn(Dispatchers.IO)
}