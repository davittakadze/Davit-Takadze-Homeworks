package com.example.homeworkstbc.domain.usecase

import com.example.homeworkstbc.domain.repository.FormFieldsRepository
import javax.inject.Inject

class GetFormUseCase @Inject constructor(private val formFieldsRepository: FormFieldsRepository) {
    suspend operator fun invoke() = formFieldsRepository.getFields()
}