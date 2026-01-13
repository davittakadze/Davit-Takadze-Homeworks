package com.example.homeworkstbc.domain.repository

import android.graphics.Bitmap
import android.net.Uri

interface ImageRepository {
    suspend fun processAndUploadImage(uri: Uri): String?
    suspend fun createTempImageFile(): Uri
}