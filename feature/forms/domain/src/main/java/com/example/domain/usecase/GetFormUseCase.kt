package com.example.domain.usecase

import com.example.domain.repository.FormFieldsRepository
import javax.inject.Inject

class GetFormUseCase @Inject constructor(private val formFieldsRepository: FormFieldsRepository) {
    suspend operator fun invoke() = formFieldsRepository.getFields()
}