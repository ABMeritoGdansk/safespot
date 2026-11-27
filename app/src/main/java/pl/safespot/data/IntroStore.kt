package pl.safespot.data

import android.content.Context

class IntroStore(context: Context) {
    private val prefs = context.getSharedPreferences("safespot", Context.MODE_PRIVATE)

    fun seen(): Boolean = prefs.getBoolean(KEY, false)

    fun markSeen() {
        prefs.edit().putBoolean(KEY, true).apply()
    }

    private companion object {
        const val KEY = "intro_seen"
    }
}
