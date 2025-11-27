package com.example.homeworkstbc.presentation.screen.register

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.repository.UserDataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.String

@HiltViewModel
class RegisterViewModel @Inject constructor(private val repository: UserDataRepository) : ViewModel() {

    private val _sideEffect = MutableSharedFlow<RegisterSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    fun onEvent(event: RegisterEvent) {
        when(event) {
            is RegisterEvent.ReadData -> readData()
            is RegisterEvent.SaveData -> saveData(event.firstName, event.lastName, event.email)
            is RegisterEvent.ClearData -> clearData()
        }
    }

    private fun saveData(firstName: String, lastName: String, email: String) {

        if (!isValidData(firstName, lastName, email)) return

        viewModelScope.launch {
            repository.saveUserData(firstName, lastName, email)
            _sideEffect.emit(RegisterSideEffect.SaveData)
        }
    }

    private fun isValidData(firstName: String, lastName: String, email: String) : Boolean {
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError(ErrorStrings().emptyFields))
            }
            return false
        }

        val isValidEmail = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (!isValidEmail) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError(ErrorStrings().email))
            }
            return false
        }

        return true
    }

    private fun readData() {
        viewModelScope.launch {
            val userData = repository.readUserData.first()
            _sideEffect.emit(RegisterSideEffect.ReadData(userData))
        }
    }

    private fun clearData() {
        viewModelScope.launch {
            repository.clearUserData()
            _sideEffect.emit(RegisterSideEffect.ClearData)
        }
    }
}