package pl.safespot.data

import android.content.Context
import java.util.UUID

class InstallationIdStore(context: Context) {
    private val preferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun get(): String {
        val existing = preferences.getString(KEY, null)
        if (existing != null) {
            return existing
        }
        val created = UUID.randomUUID().toString().replace("-", "")
        preferences.edit().putString(KEY, created).apply()
        return created
    }

    private companion object {
        const val PREFS = "safespot"
        const val KEY = "installation_id"
    }
}
