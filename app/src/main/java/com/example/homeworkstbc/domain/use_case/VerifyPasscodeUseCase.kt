package com.example.homeworkstbc.domain.use_case

import jakarta.inject.Inject

class VerifyPasscodeUseCase @Inject constructor(
) {
    operator fun invoke(enteredPasscode: String): Boolean {
        val correctPasscode = "0934"
        return enteredPasscode == correctPasscode
    }
}