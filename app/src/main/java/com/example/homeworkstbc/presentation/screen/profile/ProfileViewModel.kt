package com.example.homeworkstbc.presentation.screen.profile

import android.net.Uri
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.usecase.CreateTempImageFileUseCase
import com.example.homeworkstbc.domain.usecase.ProcessImageUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.common.StringEnum
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val processImageUseCase: ProcessImageUseCase,
    private val createTempImageFileUseCase: CreateTempImageFileUseCase,
) : BaseViewModel<ProfileState, ProfileEvent, ProfileSideEffect>(ProfileState()) {

    override fun onEvent(event: ProfileEvent) {
        when (event) {
            is ProfileEvent.SetSelectedImage -> setSelectedImage(event.uri)
            is ProfileEvent.UploadCurrentImage -> uploadCurrentImage(event.uri)
            is ProfileEvent.CreateTempImageFile -> createTempImageFile()
        }
    }

    private fun setSelectedImage(uri: Uri) {
        updateState {
            it.copy(
                cameraImageUri = uri,
                profileImage = uri.toString()
            )
        }
    }

    private fun createTempImageFile() {
        viewModelScope.launch {
            val uri = createTempImageFileUseCase()
            updateState { it.copy(cameraImageUri = uri) }
            emitSideEffect(ProfileSideEffect.UseCameraImageUri(uri))
        }
    }

    private fun uploadCurrentImage(uri: Uri) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }

            val imageUrl = processImageUseCase(uri)

            if (imageUrl != null) {
                updateState { it.copy(profileImage = imageUrl, isLoading = false) }
            } else {
                updateState { it.copy(isLoading = false) }
                emitSideEffect(ProfileSideEffect.ShowError(StringEnum.IMAGE_UPLOAD_FAILED))
            }
        }
    }
}