package com.example.homeworkstbc.domain.use_case


import com.example.homeworkstbc.domain.Resource
import com.example.homeworkstbc.domain.model.RegisterResult
import com.example.homeworkstbc.domain.repository.RegisterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val registerRepository: RegisterRepository
) {
    operator fun invoke(email: String, password: String): Flow<Resource<RegisterResult>> {
        return registerRepository.registerUser(email, password)
    }
}