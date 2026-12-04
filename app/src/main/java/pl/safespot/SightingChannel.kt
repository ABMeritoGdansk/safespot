package pl.safespot

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

const val SIGHTING_CHANNEL_ID = "sightings"

fun Context.ensureSightingChannel() {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        return
    }
    val channel = NotificationChannel(
        SIGHTING_CHANNEL_ID,
        getString(R.string.notification_channel),
        NotificationManager.IMPORTANCE_HIGH,
    )
    getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
}
