package com.example.homeworkstbc.presentation.screen.profile

import android.net.Uri

sealed interface ProfileEvent {
    data class UploadCurrentImage(val uri: Uri) : ProfileEvent
    data object CreateTempImageFile : ProfileEvent
    data class SetSelectedImage(val uri: Uri) : ProfileEvent
}