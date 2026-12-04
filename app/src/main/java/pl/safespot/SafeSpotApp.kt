package pl.safespot

import android.app.Application
import android.content.pm.ApplicationInfo
import android.os.Build
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck

class SafeSpotApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
        ensureSightingChannel()
        val appCheck = FirebaseAppCheck.getInstance()
        installAppCheck(appCheck, useDebugAppCheck())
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
}
