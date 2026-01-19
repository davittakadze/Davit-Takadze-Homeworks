package com.example.homeworkstbc.di

import com.example.homeworkstbc.domain.repository.ProductRepository
import com.example.homeworkstbc.domain.usecase.product.GetProductsUseCase
import com.example.homeworkstbc.domain.usecase.validator.EmailValidatorUseCase
import com.example.homeworkstbc.domain.usecase.validator.EmptyFieldsValidator
import com.example.homeworkstbc.domain.usecase.validator.PasswordValidatorUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    @Singleton
    fun provideEmailValidatorUseCase(): EmailValidatorUseCase {
        return EmailValidatorUseCase()
    }

    @Provides
    @Singleton
    fun provideEmptyFieldsValidatorUseCase(): EmptyFieldsValidator {
        return EmptyFieldsValidator()
    }

    @Provides
    @Singleton
    fun providePasswordValidatorUseCase(): PasswordValidatorUseCase {
        return PasswordValidatorUseCase()
    }

    @Provides
    @Singleton
    fun provideGetProductsUseCase(productRepository: ProductRepository): GetProductsUseCase {
        return GetProductsUseCase(productRepository)
    }
}