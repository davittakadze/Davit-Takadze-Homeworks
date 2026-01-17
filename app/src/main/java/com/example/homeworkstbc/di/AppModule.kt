package com.example.homeworkstbc.di

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.domain.usecase.validator.EmailValidatorUseCase
import com.example.homeworkstbc.domain.usecase.validator.EmptyFieldsValidator
import com.example.homeworkstbc.domain.usecase.validator.PasswordValidatorUseCase
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideHandleResponse(): HandleResponse {
        return HandleResponse()
    }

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
}