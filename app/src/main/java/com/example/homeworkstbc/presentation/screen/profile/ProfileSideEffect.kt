package com.example.homeworkstbc.presentation.screen.profile

import android.net.Uri
import com.example.homeworkstbc.presentation.common.StringEnum

sealed class ProfileSideEffect {
    data class ShowError(val message: StringEnum) : ProfileSideEffect()
    data class UseCameraImageUri(val uri: Uri) : ProfileSideEffect()
}