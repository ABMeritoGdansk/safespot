package pl.safespot.data

import android.content.Context
import java.util.UUID

class InstallationIdStore(context: Context) {
    private val preferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun get(): String = stored(KEY, 32)

    fun getSecret(): String = stored(SECRET, 64)

    private fun stored(key: String, hexLength: Int): String {
        val existing = preferences.getString(key, null)
        if (existing != null && existing.matches(Regex("^[0-9a-f]{$hexLength}$"))) {
            return existing
        }
        val created = buildString {
            while (length < hexLength) {
                append(UUID.randomUUID().toString().replace("-", ""))
            }
        }.take(hexLength)
        preferences.edit().putString(key, created).commit()
        return created
    }

    private companion object {
        const val PREFS = "safespot"
        const val KEY = "installation_id"
        const val SECRET = "watch_proof"
    }
}
