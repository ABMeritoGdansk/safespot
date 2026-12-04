package pl.safespot

import android.util.Log
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory

internal fun installAppCheck(appCheck: FirebaseAppCheck, useDebug: Boolean) {
    if (useDebug) {
        Log.w("SafeSpot", "Wydanie release nie ma dostawcy debug. Zostaje Play Integrity.")
    }
    appCheck.installAppCheckProviderFactory(PlayIntegrityAppCheckProviderFactory.getInstance())
    Log.i("SafeSpot", "App Check: Play Integrity.")
}
