package com.example.homeworkstbc.presentation.screen.security

import com.example.homeworkstbc.presentation.screen.security.passcode.PasscodeKey

data class SecurityState(
    val enteredPasscode: String = "",
    val passcodeKeys: List<PasscodeKey> = emptyList(),
    val filledDotsCount: Int = 0
)