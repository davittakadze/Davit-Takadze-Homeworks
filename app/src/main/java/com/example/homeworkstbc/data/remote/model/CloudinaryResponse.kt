package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CloudinaryResponse(
    @SerialName("secure_url") val url: String
)