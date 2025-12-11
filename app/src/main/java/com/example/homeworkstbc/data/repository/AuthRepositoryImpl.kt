package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class AuthRepositoryImpl(
    private val firebaseAuth: FirebaseAuth,
    private val sessionManager: SessionManager
) : AuthRepository {

    override suspend fun login(email: String, password: String): String {
        return suspendCoroutine { continuation ->
            firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userId = task.result?.user?.uid ?: throw Exception("User ID not found")

                        sessionManager.saveUserId(userId)
                        continuation.resume(userId)
                    } else {
                        continuation.resumeWithException(task.exception ?: Exception("Login failed"))
                    }
                }
        }
    }
    override suspend fun register(email: String, password: String): String {
    }
}