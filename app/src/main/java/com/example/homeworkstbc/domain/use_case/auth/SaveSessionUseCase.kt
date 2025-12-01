package com.example.homeworkstbc.domain.use_case.auth

import com.example.homeworkstbc.domain.repository.log_in.LogInRepository
import javax.inject.Inject

class SaveSessionUseCase @Inject constructor(
    private val logInRepository: LogInRepository
) {
    suspend operator fun invoke(token: String, email: String) {
        logInRepository.saveSession(token, email)
    }
}