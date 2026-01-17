package com.example.homeworkstbc.domain.usecase.validator

import jakarta.inject.Inject

class EmptyFieldsValidator @Inject constructor() {
    operator fun invoke(email: String, password: String): Boolean =
        email.isBlank() || password.isBlank()
}