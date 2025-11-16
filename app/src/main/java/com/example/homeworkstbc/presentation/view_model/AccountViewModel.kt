package com.example.homeworkstbc.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.data.auth.RetrofitInstance
import com.example.homeworkstbc.data.auth.model.UserListResponseDto
import com.example.homeworkstbc.presentation.AuthUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class AccountViewModel(private val tokenManager: TokenManager) : ViewModel() {
    private val apiService = RetrofitInstance.userApi
    private val _uiStateEmail = MutableStateFlow<String>("Loading...")
    val uiStateEmail: StateFlow<String> = _uiStateEmail

    private val _usersListState = MutableStateFlow<AuthUiState<UserListResponseDto>>(AuthUiState.Idle)
    val usersListState: StateFlow<AuthUiState<UserListResponseDto>> = _usersListState

    init {
        loadEmail()
        loadUsers()
    }
    private fun loadEmail() {
        viewModelScope.launch {
            tokenManager.getEmail().collect { email ->
                if (!email.isNullOrBlank()) {
                    _uiStateEmail.value = email
                } else {
                    _uiStateEmail.value = "Email not found"
                }
            }
        }
    }

    private val _logoutEvent = MutableSharedFlow<Unit>()
    val logoutEvent: SharedFlow<Unit> = _logoutEvent.asSharedFlow()

    fun logOut() {
        viewModelScope.launch {
            tokenManager.clearSession()
            _logoutEvent.emit(Unit)
        }
    }

    private fun loadUsers() {
        _usersListState.value = AuthUiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = apiService.getUsers(page = 1)

                if (response.isSuccessful) {
                    _usersListState.value = AuthUiState.Success(response.body()!!)
                } else {
                    _usersListState.value = AuthUiState.Error("Failed to load users")
                }
            } catch (e: Exception) {
                _usersListState.value = AuthUiState.Error("Unknown Error: ${e.message}")
            }
        }
    }
}