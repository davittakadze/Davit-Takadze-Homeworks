package com.example.homeworkstbc.domain.usecase.register

import com.example.homeworkstbc.domain.repository.RegisterRepository
import jakarta.inject.Inject

class RegisterUseCase @Inject constructor(private val registerRepository: RegisterRepository) {
    suspend operator fun invoke(email: String, password: String) =
        registerRepository.register(email = email, password = password)
}