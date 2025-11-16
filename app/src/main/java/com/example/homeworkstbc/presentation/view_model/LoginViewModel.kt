package com.example.homeworkstbc.presentation.view_model

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.data.auth.RetrofitInstance
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.ErrorResponseDto
import com.example.homeworkstbc.data.auth.model.LogInResponseDto
import com.example.homeworkstbc.presentation.AuthUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okio.IOException

class LoginViewModel(private val tokenManager: TokenManager) : ViewModel() {
    private val loginApiService = RetrofitInstance.loginApi
    private val _logInState = MutableStateFlow<AuthUiState<LogInResponseDto>>(AuthUiState.Idle)
    val logInState: StateFlow<AuthUiState<LogInResponseDto>> = _logInState

    fun logIn(email: String, password: String, checkBoxIsChecked: Boolean) {
        if (email.isEmpty() || password.isEmpty()) {
            _logInState.value = AuthUiState.Error("Fill all fields")
            return
        }

        val isValidEmail = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (!isValidEmail) {
            _logInState.value = AuthUiState.Error("Enter correct email")
            return
        }

        _logInState.value = AuthUiState.Loading

        viewModelScope.launch {
            try {
                val request = AuthRequestDto(email = email, password = password)
                val response = loginApiService.logIn(request)

                if (response.isSuccessful) {
                    val loginResponse = response.body()!!
                    _logInState.value = AuthUiState.Success(loginResponse)

                    if (checkBoxIsChecked) {
                        tokenManager.saveToken(loginResponse.token)
                        tokenManager.saveEmail(email)
                    }


                } else {
                    val errorBody = response.errorBody()?.string() ?: ""
                    val errorDto = Json.decodeFromString<ErrorResponseDto>(errorBody)

                    _logInState.value = AuthUiState.Error(errorDto.error)
                }
            } catch (e: IOException) {
                _logInState.value = AuthUiState.Error("Network error. Please check connection")
            } catch (e: Exception) {
                _logInState.value = AuthUiState.Error("An unknown error occurred")
            }
        }
    }
}