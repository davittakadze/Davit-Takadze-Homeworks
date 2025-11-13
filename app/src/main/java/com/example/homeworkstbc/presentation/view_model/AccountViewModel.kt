package com.example.homeworkstbc.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.TokenManager
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AccountViewModel(private val tokenManager: TokenManager) : ViewModel() {
    private val _logOutEvent = Channel<Unit>()
    val logOutEvent = _logOutEvent.receiveAsFlow()

    fun logOut() {
        viewModelScope.launch {
            tokenManager.clearToken()
            _logOutEvent.send(Unit)
        }
    }

}