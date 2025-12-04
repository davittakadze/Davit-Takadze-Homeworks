package com.example.homeworkstbc.data.source.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    @SerialName("full_name")
    val fullName: String,
    val email: String,
    @SerialName("activation_status")
    val activationStatus: Int,
    @SerialName("profile_image_url")
    val profileImageUrl: String?,
    @SerialName("last_active_description")
    val lastActiveDesc: String
)