package com.example.homeworkstbc.data.repository.register

import com.example.homeworkstbc.data.remote.apiService.RegisterApiService
import com.example.homeworkstbc.data.remote.model.AuthRequestDto
import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.asResource
import com.example.homeworkstbc.domain.model.RegisterResult
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val registerApi: RegisterApiService,
    private val handleRepository: HandleResponse
): RegisterRepository {
    override fun registerUser(email: String, password: String): Flow<Resource<RegisterResult>> {
        val result = handleRepository.safeApiCall {
            registerApi.register(AuthRequestDto(email, password))
        }.asResource { registerResponseDto ->
            RegisterResult(id = registerResponseDto.id, token = registerResponseDto.token)
        }
        return result
    }
}