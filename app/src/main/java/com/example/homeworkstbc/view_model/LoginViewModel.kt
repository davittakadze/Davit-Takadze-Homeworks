package com.example.homeworkstbc.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.AuthUiState
import com.example.homeworkstbc.network.AuthRequest
import com.example.homeworkstbc.network.ErrorResponse
import com.example.homeworkstbc.network.LoginResponse
import com.example.homeworkstbc.network.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import android.util.Patterns


class LoginViewModel : ViewModel() {
    private val apiService = RetrofitInstance.api

    private val _loginState = MutableStateFlow<AuthUiState<LoginResponse>>(AuthUiState.Idle)

    val loginState: StateFlow<AuthUiState<LoginResponse>> = _loginState

    fun loginUser(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _loginState.value = AuthUiState.Error("Fill fields")
            return
        }

        val isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (!isValid) {
            _loginState.value = AuthUiState.Error("Enter correct Email")
            return
        }

        _loginState.value = AuthUiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val request = AuthRequest(email = email, password = password)
                val response = apiService.login(request)

                if (response.isSuccessful) {
                    val loginResponse = response.body()!!
                    _loginState.value = AuthUiState.Success(loginResponse)
                } else {
                    val errorBody = response.errorBody()?.string() ?: ""
                    val errorResponse = Json.decodeFromString<ErrorResponse>(errorBody)
                    _loginState.value = AuthUiState.Error(errorResponse.error)
                }

            } catch (e: Exception) {
                _loginState.value = AuthUiState.Error("Network error: ${e.message}")
            }
        }
    }
}