package com.example.homeworkstbc.presentation.screen.register

import android.util.Patterns.EMAIL_ADDRESS
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.common.StringEnum

class RegisterViewModel : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(
    initialState = RegisterState()
) {
    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.EmailChanged -> {
                updateState { it.copy(email = event.value) }
            }
            is RegisterEvent.PasswordChanged -> {
                updateState { it.copy(password = event.value) }
            }
            is RegisterEvent.NextClicked -> {
                checkRegister()
            }
        }
    }

    private fun checkRegister() {
        val currentEmail = state.value.email
        val currentPassword = state.value.password

        val isEmailValid = EMAIL_ADDRESS.matcher(currentEmail).matches()
        val isPasswordValid = currentPassword.length >= 8

        if (isEmailValid && isPasswordValid) {
            emitSideEffect(RegisterSideEffect.NavigateToUserName)
        } else {
            val errorMsg = when {
                !isEmailValid -> StringEnum.INCORRECT_EMAIL
                else -> StringEnum.INCORRECT_PASSWORD
            }
            emitSideEffect(RegisterSideEffect.ShowSnackbar(errorMsg))
        }
    }
}