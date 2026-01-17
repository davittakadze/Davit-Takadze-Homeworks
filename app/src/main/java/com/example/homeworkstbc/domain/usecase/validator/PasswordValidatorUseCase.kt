package com.example.homeworkstbc.domain.usecase.validator

import jakarta.inject.Inject

class PasswordValidatorUseCase @Inject constructor() {
    operator fun invoke(password: String): Boolean = password.isNotBlank()
}