package com.phone.locker.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import com.phone.locker.R

/**
 * Placeholder foreground service for background focus music.
 *
 * The manifest already declares this service (mediaPlayback), so it must
 * exist or the build fails. Wire a MediaPlayer / ExoPlayer in here later
 * to play built-in lo-fi/rain sounds or stream online tracks.
 * For now it simply runs with an ongoing notification so the service
 * type is valid and the app never crashes.
 */
class MusicService : Service() {

    companion object {
        private const val CHANNEL_ID = "focus_music_channel"
        private const val NOTIFICATION_ID = 2001
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(NOTIFICATION_ID, buildNotification())
        return START_STICKY
    }

    private fun buildNotification(): Notification {
        val channel = NotificationChannel(
            CHANNEL_ID,
            getString(R.string.notification_channel_name),
            NotificationManager.IMPORTANCE_LOW
        ).apply { description = getString(R.string.notification_channel_desc) }

        val nm = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            nm.createNotificationChannel(channel)
        }

        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(this)
        }

        return builder
            .setContentTitle(getString(R.string.music_title))
            .setContentText(getString(R.string.music_playing))
            .setSmallIcon(R.drawable.ic_monitor)
            .setOngoing(true)
            .build()
    }
}
