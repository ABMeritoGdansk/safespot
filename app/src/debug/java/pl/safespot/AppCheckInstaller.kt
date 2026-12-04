package pl.safespot

import android.util.Log
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory

internal fun installAppCheck(appCheck: FirebaseAppCheck, useDebug: Boolean) {
    if (useDebug) {
        // Emulator nie przechodzi Play Integrity. Token debug jest w konsoli Firebase.
        appCheck.installAppCheckProviderFactory(DebugAppCheckProviderFactory.getInstance())
        Log.i("SafeSpot", "App Check: debug provider na emulatorze.")
        return
    }
    appCheck.installAppCheckProviderFactory(PlayIntegrityAppCheckProviderFactory.getInstance())
    Log.i("SafeSpot", "App Check: Play Integrity.")
}
