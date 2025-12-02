package com.example.homeworkstbc.presentation.screen.security

import com.example.homeworkstbc.presentation.screen.security.passcode.PasscodeKey

sealed class SecurityEvent {
    data object LoadPasscodeKeys : SecurityEvent()
    data class HandleKeyPress(val key: PasscodeKey) : SecurityEvent()
}