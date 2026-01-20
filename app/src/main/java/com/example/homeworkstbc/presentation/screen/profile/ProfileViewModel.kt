package com.example.homeworkstbc.presentation.screen.profile

import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.usecase.datastore.ClearDataStoreUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class ProfileViewModel @Inject constructor(private val clearDataStoreUseCase: ClearDataStoreUseCase) : BaseViewModel<ProfileState, ProfileEvent, ProfileSideEffect>(ProfileState()) {

    override fun onEvent(event: ProfileEvent) {
        when(event) {
            ProfileEvent.LogOut -> logOut()
        }
    }

    private fun logOut() {
        viewModelScope.launch {
            clearDataStoreUseCase.invoke()
            emitSideEffect(ProfileSideEffect.NavigateToStart)
        }
    }
}