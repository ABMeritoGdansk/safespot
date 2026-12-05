package pl.safespot.data

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class WatchRepository(
    private val installationId: String,
    private val watchProof: String,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
) {
    suspend fun save(
        enabled: Boolean,
        token: String,
        latitude: Double,
        longitude: Double,
        radiusMeters: Int,
        quietHours: QuietHours?,
    ) {
        ensureWatchProof(firestore, installationId, watchProof)
        firestore.collection(WATCHES).document(installationId).set(
            mapOf(
                "enabled" to enabled,
                "token" to token,
                "proof" to watchProof,
                "latitude" to latitude,
                "longitude" to longitude,
                "radiusMeters" to radiusMeters.toLong(),
                "updatedAt" to Timestamp.now(),
            ) + quietHoursFields(quietHours),
        ).await()
    }

    suspend fun delete() {
        firestore.collection(WATCHES).document(installationId).delete().await()
    }

    private fun quietHoursFields(quietHours: QuietHours?): Map<String, Long> {
        if (quietHours == null || quietHours.isEmpty) {
            return emptyMap()
        }
        return mapOf(
            "quietStartHour" to quietHours.startHour.toLong(),
            "quietEndHour" to quietHours.endHour.toLong(),
        )
    }

    private companion object {
        const val WATCHES = "watches"
    }
}
