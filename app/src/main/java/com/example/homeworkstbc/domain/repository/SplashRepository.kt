package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.data.data_store_module.SessionKeys
import kotlinx.coroutines.flow.first

interface SplashRepository {
    suspend fun isUserAuthorized() : Boolean
}