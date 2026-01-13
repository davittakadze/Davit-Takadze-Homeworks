package com.example.homeworkstbc.presentation.screen.profile

import android.net.Uri

sealed interface ProfileEvent {
    data class ProcessImage(val uri: Uri) : ProfileEvent
    data object CreateTempImageFile : ProfileEvent
}