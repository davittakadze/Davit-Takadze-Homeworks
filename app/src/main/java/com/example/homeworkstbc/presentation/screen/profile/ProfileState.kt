package com.example.homeworkstbc.presentation.screen.profile

import android.net.Uri

data class ProfileState (
    val profileImage: String? = null,
    val cameraImageUri: Uri? = null,
    val isLoading: Boolean = false
)