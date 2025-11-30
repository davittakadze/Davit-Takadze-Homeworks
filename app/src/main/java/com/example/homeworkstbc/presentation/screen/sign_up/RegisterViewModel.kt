package com.example.homeworkstbc.presentation.screen.sign_up

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.auth.model.AuthRequestDto
import com.example.homeworkstbc.domain.Resource
import com.example.homeworkstbc.data.repository.RegisterRepositoryImpl
import com.example.homeworkstbc.domain.use_case.RegisterUserUseCase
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
class RegisterViewModel @Inject constructor(private val registerUserUseCase: RegisterUserUseCase) : ViewModel() {

    private val _sideEffect = MutableSharedFlow<RegisterSideEffect>()
    val sideEffect: SharedFlow<RegisterSideEffect> = _sideEffect.asSharedFlow()

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()

    fun onEvent(event: RegisterEvent) {
        when(event) {
            is RegisterEvent.RegisterUser -> registerUser(event.email, event.password, event.repeatPassword)
        }
    }

    private fun registerUser(email: String, password: String, repeatPassword: String) {

        if (email.isBlank() || password.isBlank() || repeatPassword.isBlank()) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError(GetStringIds.fillFields))
            }
            return
        }

        if (password != repeatPassword) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError(GetStringIds.repeatedPassword))
            }
            return
        }

        if (password.length < 6) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError(GetStringIds.passwordCharacters))
            }
            return
        }

        val isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (!isValid) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError(GetStringIds.enterCorrectEmail))
            }
            return
        }


        viewModelScope.launch {

            registerUserUseCase.invoke(email = email, password = password).collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        _state.update { it.copy(loader = false) }
                        _sideEffect.emit(RegisterSideEffect.ShowResourceError(resource.message))
                    }
                    is Resource.Loader -> _state.update { it.copy(loader = true) }
                    is Resource.Success -> {
                        _state.update { it.copy(loader = false) }

                        _sideEffect.emit(RegisterSideEffect.NavigateToLogin)
                    }
                }
            }
        }
    }
}