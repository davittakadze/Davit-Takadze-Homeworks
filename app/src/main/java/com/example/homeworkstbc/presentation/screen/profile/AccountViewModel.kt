package com.example.homeworkstbc.presentation.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.use_case.auth.GetUserEmailUseCase
import com.example.homeworkstbc.domain.use_case.auth.LogoutUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(private val getUserEmailUseCase: GetUserEmailUseCase, private val logoutUserUseCase: LogoutUserUseCase) : ViewModel() {

    private val _sideEffect = MutableSharedFlow<AccountSideEffect>()
    val sideEffect: SharedFlow<AccountSideEffect> = _sideEffect.asSharedFlow()

    private val _state = MutableStateFlow(AccountState())
    val state = _state.asStateFlow()

    fun onEvent(event: AccountEvent) {
        when (event) {
            AccountEvent.LoadEmail -> loadEmail()
            AccountEvent.LogOut -> logOut()
        }
    }

    private fun loadEmail() {
        viewModelScope.launch {
            getUserEmailUseCase.invoke().collect { email ->
                if (!email.isNullOrBlank()) {
                    _state.update { it.copy(token = email) }
                } else {
                    _state.update { it.copy(token = null) }
                }
            }
        }
    }

    private fun logOut() {
        viewModelScope.launch {
            logoutUserUseCase.invoke()

            _sideEffect.emit(AccountSideEffect.NavigateToLogin)
        }
    }
}