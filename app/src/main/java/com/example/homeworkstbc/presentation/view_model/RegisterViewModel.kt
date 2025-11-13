package com.example.homeworkstbc.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.presentation.AuthUiState
import com.example.homeworkstbc.data.auth.AuthRequestDto
import com.example.homeworkstbc.data.auth.ErrorResponseDto
import com.example.homeworkstbc.data.auth.RegisterResponseDto
import com.example.homeworkstbc.data.auth.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import android.util.Patterns
import com.example.homeworkstbc.data.TokenManager

class RegisterViewModel(private val tokenManager: TokenManager) : ViewModel() {

    private val apiService = RetrofitInstance.api

    private val _registerState = MutableStateFlow<AuthUiState<RegisterResponseDto>>(AuthUiState.Idle)
    val registerState: StateFlow<AuthUiState<RegisterResponseDto>> = _registerState

    fun registerUser(email: String, password: String) {


        if (email.isBlank() || password.isBlank()) {
            _registerState.value = AuthUiState.Error("Fill fields")
            return
        }
        val isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()


        if (!isValid) {
            _registerState.value = AuthUiState.Error("Enter correct Email")
            return
        }

        _registerState.value = AuthUiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val request = AuthRequestDto(email = email, password = password)

                val response = apiService.register(request)

                if (response.isSuccessful) {
                    val registerResponse = response.body()!!
                    _registerState.value = AuthUiState.Success(registerResponse)

                    tokenManager.saveToken(registerResponse.token)
                } else {
                    val errorBody = response.errorBody()?.string() ?: ""
                    val errorResponse = Json.decodeFromString<ErrorResponseDto>(errorBody)
                    _registerState.value = AuthUiState.Error(errorResponse.error)
                }

            } catch (e: Exception) {
                _registerState.value = AuthUiState.Error("Network error: ${e.message}")
            }
        }
    }
}