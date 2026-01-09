package com.example.homeworkstbc

import android.annotation.SuppressLint
import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.util.Log
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {

    companion object {
        const val CHANNEL_ONE = "channel_one"
        const val CHANNEL_TWO = "channel_two"
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()

        FirebaseMessaging.getInstance().token.addOnCompleteListener(OnCompleteListener { task ->
            if (!task.isSuccessful) {
                Log.w(
                    "FirebaseClaudMessage",
                    "Fetching FCM registration token failed",
                    task.exception
                )
                return@OnCompleteListener
            }

            val token = task.result

            Log.d("FirebaseClaudMessage", token)
        })
    }

    @SuppressLint("ObsoleteSdkInt")
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelOne = NotificationChannel(
                CHANNEL_ONE,
                "Channel One",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = getString(R.string.go_to_home_screen)
            }

            val channelTwo = NotificationChannel(
                CHANNEL_TWO,
                "Channel Two",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = getString(R.string.go_to_registration_screen)
            }

            val notificationManager =
                getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channelOne)
            notificationManager.createNotificationChannel(channelTwo)
        }
    }
}