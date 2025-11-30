package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.Resource
import com.example.homeworkstbc.domain.model.LoginResult
import com.example.homeworkstbc.domain.repository.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SaveSessionUseCase @Inject constructor(
    private val logInRepository: LogInRepository
) {
    suspend operator fun invoke(token: String, email: String) {
        logInRepository.saveSession(token, email)
    }
}