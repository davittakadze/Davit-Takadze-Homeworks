package com.example.homeworkstbc.presentation.notification

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.navigation.NavDeepLinkBuilder
import com.example.homeworkstbc.App
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.screen.activity.MainActivity
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppNotificationManager @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    fun showNotification(title: String, message: String, type: String?) {
        val (channelId, destinationId) = when (type) {
            "channel one" -> Pair(App.CHANNEL_ONE, R.id.homeFragment)
            "channel two" -> Pair(App.CHANNEL_TWO, R.id.accountFragment)
            else -> Pair(App.CHANNEL_ONE, R.id.homeFragment)
        }

        val pendingIntent = NavDeepLinkBuilder(context)
            .setGraph(R.navigation.nav_graph)
            .setDestination(destinationId)
            .setComponentName(MainActivity::class.java)
            .createPendingIntent()

        val builder = NotificationCompat.Builder(context,channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
            == PackageManager.PERMISSION_GRANTED) {
            NotificationManagerCompat.from(context).notify(
                System.currentTimeMillis().toInt(),
                builder.build()
            )
        }
    }
}