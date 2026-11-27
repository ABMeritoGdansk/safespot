package pl.safespot

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.ApplicationInfo
import android.os.Build
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory

class SafeSpotApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
        createSightingChannel()
        val appCheck = FirebaseAppCheck.getInstance()
        if (useDebugAppCheck()) {
            // Emulator nie przechodzi Play Integrity. Token debug jest w konsoli Firebase.
            appCheck.installAppCheckProviderFactory(DebugAppCheckProviderFactory.getInstance())
            Log.i(TAG, "App Check: debug provider na emulatorze.")
        } else {
            appCheck.installAppCheckProviderFactory(PlayIntegrityAppCheckProviderFactory.getInstance())
            Log.i(TAG, "App Check: Play Integrity.")
        }
    }

    private fun useDebugAppCheck(): Boolean {
        val debuggable = (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
        val fingerprint = Build.FINGERPRINT
        val emulator = fingerprint.startsWith("generic")
            || fingerprint.contains("emulator")
            || Build.MODEL.contains("Emulator")
            || Build.MODEL.contains("Android SDK built for")
            || Build.PRODUCT.contains("sdk_gphone")
            || Build.PRODUCT.contains("sdk_google")
            || Build.HARDWARE.contains("goldfish")
            || Build.HARDWARE.contains("ranchu")
        return debuggable && emulator
    }

    private fun createSightingChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return
        }
        val channel = NotificationChannel(
            CHANNEL_ID,
            getString(R.string.notification_channel),
            NotificationManager.IMPORTANCE_HIGH,
        )
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    private companion object {
        const val TAG = "SafeSpot"
        const val CHANNEL_ID = "sightings"
    }
}
