package com.example.homeworkstbc.domain.usecase

import android.net.Uri
import com.example.homeworkstbc.domain.repository.ImageRepository
import jakarta.inject.Inject

class CreateTempImageFileUseCase @Inject constructor(private val imageRepository: ImageRepository) {
    suspend operator fun invoke(): Uri = imageRepository.createTempImageFile()
}