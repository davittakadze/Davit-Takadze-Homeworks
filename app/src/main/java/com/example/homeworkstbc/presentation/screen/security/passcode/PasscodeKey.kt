package com.example.homeworkstbc.presentation.screen.security.passcode

sealed class PasscodeKey {
    data class Number(val value: Int) : PasscodeKey()
    object Fingerprint : PasscodeKey()
    object Backspace : PasscodeKey()
}