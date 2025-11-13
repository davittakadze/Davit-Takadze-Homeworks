package com.example.homeworkstbc.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.presentation.AuthUiState
import com.example.homeworkstbc.data.auth.AuthRequestDto
import com.example.homeworkstbc.data.auth.ErrorResponseDto
import com.example.homeworkstbc.data.auth.LoginResponseDto
import com.example.homeworkstbc.data.auth.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import android.util.Patterns
import com.example.homeworkstbc.data.TokenManager


class LoginViewModel(private val tokenManager: TokenManager) : ViewModel() {
    private val apiService = RetrofitInstance.api
    private val _loginState = MutableStateFlow<AuthUiState<LoginResponseDto>>(AuthUiState.Idle)
    val loginState: StateFlow<AuthUiState<LoginResponseDto>> = _loginState

    fun loginUser(email: String, password: String) : Boolean {
        if (email.isBlank() || password.isBlank()) {
            _loginState.value = AuthUiState.Error("Fill fields")
            return false
        }

        val isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (!isValid) {
            _loginState.value = AuthUiState.Error("Enter correct Email")
            return false
        }

        var result = false
        _loginState.value = AuthUiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val request = AuthRequestDto(email = email, password = password)
                val response = apiService.login(request)

                if (response.isSuccessful) {
                    val loginResponse = response.body()!!
                    _loginState.value = AuthUiState.Success(loginResponse)

                    tokenManager.saveToken(loginResponse.token)
                    result = true
                } else {
                    val errorBody = response.errorBody()?.string() ?: ""
                    val errorResponse = Json.decodeFromString<ErrorResponseDto>(errorBody)

                    _loginState.value = AuthUiState.Error(errorResponse.error)
                }
            } catch (e: Exception) {
                _loginState.value = AuthUiState.Error("Network error: ${e.message}")
            }
        }
        return result
    }
}