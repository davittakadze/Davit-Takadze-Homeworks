package com.example.homeworkstbc.presentation.view_model

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.auth.RetrofitInstance
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.data.auth.model.ErrorResponseDto
import com.example.homeworkstbc.data.auth.model.RegisterResponseDto
import com.example.homeworkstbc.presentation.AuthUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okio.IOException

class RegisterViewModel() : ViewModel() {

    private val apiService = RetrofitInstance.registerApi

    private val _registerState = MutableStateFlow<AuthUiState<RegisterResponseDto>>(AuthUiState.Idle)
    val registerState: StateFlow<AuthUiState<RegisterResponseDto>> = _registerState

    fun registerUser(email: String, password: String, repeatPassword: String) {
        if (email.isBlank() || password.isBlank() || repeatPassword.isBlank()) {
            _registerState.value = AuthUiState.Error("Fill fields")
            return
        }

        if (password != repeatPassword) {
            _registerState.value = AuthUiState.Error("Repeated password is not same")
            return
        }

        val isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()


        if (!isValid) {
            _registerState.value = AuthUiState.Error("Enter correct Email")
            return
        }

        _registerState.value = AuthUiState.Loading

        viewModelScope.launch {
            try {
                val request = AuthRequestDto(email = email, password = password)
                val response = apiService.register(request)

                if (response.isSuccessful) {

                    val registerResponse = response.body()!!
                    _registerState.value = AuthUiState.Success(registerResponse)

                } else {
                    val errorBody = response.errorBody()?.string() ?: ""
                    val errorResponse = Json.decodeFromString<ErrorResponseDto>(errorBody)
                    _registerState.value = AuthUiState.Error(errorResponse.error)
                }

            } catch (e: IOException) {
                _registerState.value = AuthUiState.Error("Network error. Please check connection")
            } catch (e: Exception) {
                _registerState.value = AuthUiState.Error("An unknown error occurred")
            }
        }
    }
}