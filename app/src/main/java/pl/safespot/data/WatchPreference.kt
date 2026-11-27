package pl.safespot.data

import android.content.Context

data class WatchLocal(
    val enabled: Boolean,
    val radiusMeters: Int,
    val center: GeoPoint?,
)

class WatchPreference(context: Context) {
    private val preferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun read(): WatchLocal {
        val radius = preferences.getInt(RADIUS, DEFAULT_RADIUS).coerceIn(MIN_RADIUS, MAX_RADIUS)
        val latitude = preferences.getString(LATITUDE, null)?.toDoubleOrNull()
        val longitude = preferences.getString(LONGITUDE, null)?.toDoubleOrNull()
        val center = if (latitude != null && longitude != null) GeoPoint(latitude, longitude) else null
        return WatchLocal(
            enabled = preferences.getBoolean(ENABLED, false) && center != null,
            radiusMeters = radius,
            center = center,
        )
    }

    fun write(enabled: Boolean, radiusMeters: Int, center: GeoPoint?) {
        preferences.edit()
            .putBoolean(ENABLED, enabled)
            .putInt(RADIUS, radiusMeters.coerceIn(MIN_RADIUS, MAX_RADIUS))
            .putString(LATITUDE, center?.latitude?.toString())
            .putString(LONGITUDE, center?.longitude?.toString())
            .apply()
    }

    companion object {
        const val MIN_RADIUS = 200
        const val MAX_RADIUS = 5_000
        const val DEFAULT_RADIUS = 1_000
        private const val PREFS = "safespot"
        private const val ENABLED = "watch_enabled"
        private const val RADIUS = "watch_radius"
        private const val LATITUDE = "watch_lat"
        private const val LONGITUDE = "watch_lng"
    }
}
