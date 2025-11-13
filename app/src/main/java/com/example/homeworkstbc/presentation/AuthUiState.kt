package com.example.homeworkstbc.presentation


sealed class AuthUiState<out T> {
    data class Success<T>(val data: T) : AuthUiState<T>()
    data class Error(val message: String) : AuthUiState<Nothing>()
    object Loading : AuthUiState<Nothing>()
    object Idle : AuthUiState<Nothing>()
}