package com.example.homeworkstbc.data.repository.register

import com.example.homeworkstbc.data.auth.apiService.RegisterApiService
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.common.asResource
import com.example.homeworkstbc.domain.model.RegisterResult
import com.example.homeworkstbc.domain.model.Resource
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