package com.example.homeworkstbc.presentation.screen.login

import android.util.Patterns.EMAIL_ADDRESS
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.common.StringEnum

class LoginViewModel : BaseViewModel<LoginState, LoginEvent, LoginSideEffect>(
    initialState = LoginState()
) {
    override fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> {
                updateState { it.copy(email = event.value) }
            }
            is LoginEvent.PasswordChanged -> {
                updateState { it.copy(password = event.value) }
            }
            is LoginEvent.LoginClicked -> {
                checkLogin()
            }
        }
    }

    private fun checkLogin() {
        val currentEmail = state.value.email
        val currentPassword = state.value.password

        val isEmailValid = EMAIL_ADDRESS.matcher(currentEmail).matches()
        val isPasswordValid = currentPassword.length >= 8

        if (isEmailValid && isPasswordValid) {
            emitSideEffect(LoginSideEffect.NavigateToHome)
        } else {
            val errorMsg = when {
                !isEmailValid -> StringEnum.INCORRECT_EMAIL
                else -> StringEnum.INCORRECT_PASSWORD
            }
            emitSideEffect(LoginSideEffect.ShowSnackbar(errorMsg))
        }
    }
}