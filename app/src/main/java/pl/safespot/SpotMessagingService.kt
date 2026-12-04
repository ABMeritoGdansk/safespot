package pl.safespot

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import pl.safespot.data.InstallationIdStore
import pl.safespot.data.WatchPreference
import pl.safespot.data.WatchRepository

class SpotMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        val title = message.notification?.title ?: message.data["title"] ?: return
        val body = message.notification?.body ?: message.data["body"] ?: return
        ensureChannel()
        val open = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_boar)
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .setContentIntent(open)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        val manager = getSystemService(NotificationManager::class.java)
        manager.notify(message.messageId?.hashCode() ?: title.hashCode(), notification)
    }

    override fun onNewToken(token: String) {
        val saved = WatchPreference(this).read()
        val center = saved.center
        if (!saved.enabled || center == null) {
            return
        }
        val store = InstallationIdStore(this)
        val repository = WatchRepository(store.get(), store.getSecret())
        scope.launch {
            runCatching {
                repository.save(
                    enabled = true,
                    token = token,
                    latitude = center.latitude,
                    longitude = center.longitude,
                    radiusMeters = saved.radiusMeters,
                )
            }.onFailure { error ->
                Log.w(TAG, "Nie udało się zapisać nowego tokenu powiadomień", error)
            }
        }
    }

    private fun ensureChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return
        }
        val manager = getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(
            CHANNEL_ID,
            getString(R.string.notification_channel),
            NotificationManager.IMPORTANCE_HIGH,
        )
        manager.createNotificationChannel(channel)
    }

    private companion object {
        const val TAG = "SafeSpot"
        const val CHANNEL_ID = "sightings"
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }
}
