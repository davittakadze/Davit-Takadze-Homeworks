package com.example.homeworkstbc.domain.usecase

import android.net.Uri
import com.example.homeworkstbc.domain.repository.ImageRepository
import jakarta.inject.Inject

class ProcessImageUseCase @Inject constructor(private val imageRepository: ImageRepository) {
    suspend operator fun invoke(uri: Uri) = imageRepository.processAndUploadImage(uri)
}