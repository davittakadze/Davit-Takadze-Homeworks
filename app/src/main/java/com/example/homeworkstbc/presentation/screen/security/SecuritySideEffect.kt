package com.example.homeworkstbc.presentation.screen.security

sealed interface SecuritySideEffect {
    data object Success : SecuritySideEffect
    data object Wrong : SecuritySideEffect
}