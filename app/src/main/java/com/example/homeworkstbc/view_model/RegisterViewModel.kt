package com.example.homeworkstbc.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.AuthUiState
import com.example.homeworkstbc.network.AuthRequest
import com.example.homeworkstbc.network.ErrorResponse
import com.example.homeworkstbc.network.RegisterResponse
import com.example.homeworkstbc.network.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import android.util.Patterns

class RegisterViewModel : ViewModel() {

    private val apiService = RetrofitInstance.api

    private val _registerState = MutableStateFlow<AuthUiState<RegisterResponse>>(AuthUiState.Idle)
    val registerState: StateFlow<AuthUiState<RegisterResponse>> = _registerState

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
                val request = AuthRequest(email = email, password = password)

                val response = apiService.register(request)

                if (response.isSuccessful) {
                    val registerResponse = response.body()!!
                    _registerState.value = AuthUiState.Success(registerResponse)
                } else {
                    val errorBody = response.errorBody()?.string() ?: ""
                    val errorResponse = Json.decodeFromString<ErrorResponse>(errorBody)
                    _registerState.value = AuthUiState.Error(errorResponse.error)
                }

            } catch (e: Exception) {
                _registerState.value = AuthUiState.Error("Network error: ${e.message}")
            }
        }
    }
}