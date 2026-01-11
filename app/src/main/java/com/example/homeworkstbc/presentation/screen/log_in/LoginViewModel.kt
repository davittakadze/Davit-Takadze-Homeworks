package com.example.homeworkstbc.presentation.screen.log_in

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.use_case.log_in.LoginUserUseCase
import com.example.homeworkstbc.domain.use_case.auth.SaveSessionUseCase
import com.example.homeworkstbc.presentation.common.GetStringIds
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
class LoginViewModel @Inject constructor(private val loginUserUseCase: LoginUserUseCase, private val saveSessionUseCase: SaveSessionUseCase) : ViewModel() {
    private val _sideEffect = MutableSharedFlow<LoginSideEffect>()
    val sideEffect: SharedFlow<LoginSideEffect> = _sideEffect.asSharedFlow()

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun onEvent(event: LoginEvent) {
        when(event) {
            is LoginEvent.LogIn -> logIn(event.email, event.password, event.checkBoxIsChecked)
        }
    }

    private fun logIn(email: String, password: String, checkBoxIsChecked: Boolean) {
        if (email.isEmpty() || password.isEmpty()) {
            viewModelScope.launch {
                _sideEffect.emit(LoginSideEffect.ShowError(GetStringIds.fillFields))
            }
            return
        }

        if (password.length < 6) {
            viewModelScope.launch {
                _sideEffect.emit(LoginSideEffect.ShowError(GetStringIds.passwordCharacters))
            }
            return
        }

        val isValidEmail = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (!isValidEmail) {
            viewModelScope.launch {
                _sideEffect.emit(LoginSideEffect.ShowError(GetStringIds.enterCorrectEmail))
            }
            return
        }

        viewModelScope.launch {
            loginUserUseCase(email = email, password = password).collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        _state.update { it.copy(loader = false) }
                        _sideEffect.emit(LoginSideEffect.ShowResourceError(resource.message))
                    }

                    is Resource.Loader -> _state.update { it.copy(loader = resource.isLoading) }
                    is Resource.Success -> {
                        _state.update { it.copy(loader = false) }

                        if (checkBoxIsChecked) {
                            saveSessionUseCase(resource.data.token, email)
                        }
                        _sideEffect.emit(LoginSideEffect.NavigateToAcc)
                    }
                }
            }
        }
    }
}