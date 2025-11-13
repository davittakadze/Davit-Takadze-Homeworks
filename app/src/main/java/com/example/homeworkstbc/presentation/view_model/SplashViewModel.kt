package com.example.homeworkstbc.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.TokenManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SplashViewModel(val tokenManager: TokenManager) : ViewModel() {
    private val _isAuthorized = MutableStateFlow<Boolean?>(null)
    val isAuthorized: StateFlow<Boolean?> = _isAuthorized

    init {
        checkToken()
    }

    private fun checkToken() {
        viewModelScope.launch {
            // delay for test
            delay(2000)

            tokenManager.getToken().collect { token ->
                if (!token.isNullOrEmpty()) {
                    _isAuthorized.value = true
                } else {
                    _isAuthorized.value = false
                }
            }
        }
    }
}