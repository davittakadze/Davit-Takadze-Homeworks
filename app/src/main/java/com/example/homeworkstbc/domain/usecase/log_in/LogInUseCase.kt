package com.example.homeworkstbc.domain.usecase.log_in

import com.example.homeworkstbc.domain.repository.LogInRepository
import javax.inject.Inject

class LogInUseCase @Inject constructor(private val logInRepository: LogInRepository) {
    suspend operator fun invoke(email: String, password: String) =
        logInRepository.logIn(email = email, password = password)
}