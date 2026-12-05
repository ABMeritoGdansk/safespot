package pl.safespot.data

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.Source
import kotlinx.coroutines.tasks.await
import java.util.UUID

class RateLimitException : Exception()
class WorkspaceMissingException : Exception()
class RejectedWriteException : Exception()

data class SubmittedSighting(
    val sightingId: String,
    val expiresAt: Timestamp,
)

class SightingRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
    private val installationId: String,
    private val watchProof: String,
) {
    fun listen(
        onSightings: (List<Sighting>) -> Unit,
        onError: (Exception) -> Unit,
    ): ListenerRegistration {
        return activeQuery().addSnapshotListener { snapshot, error ->
            if (error != null) {
                onError(error)
                return@addSnapshotListener
            }
            onSightings(snapshot?.documents?.mapNotNull { it.toSighting() }.orEmpty())
        }
    }

    suspend fun refresh(): List<Sighting> {
        val snapshot = activeQuery().get(Source.SERVER).await()
        return snapshot.documents.mapNotNull { it.toSighting() }
    }

    suspend fun submit(
        latitude: Double,
        longitude: Double,
        category: String,
        description: String = "",
        direction: String = DIRECTION_UNKNOWN,
    ): SubmittedSighting {
        if (category !in setOf(
                CATEGORY_WILD_BOAR,
                CATEGORY_MISSING_DOG,
                CATEGORY_DOG_WITHOUT_LEASH,
                CATEGORY_OBSTACLE_ON_PATH,
                CATEGORY_OTHER_DANGERS,
            )
        ) throw RejectedWriteException()
        val cleanDescription = description.trim()
        if (cleanDescription.contains("\n") || cleanDescription.contains("\r")) {
            throw RejectedWriteException()
        }
        if (category == CATEGORY_OTHER_DANGERS && cleanDescription.length !in 1..MAX_OTHER_HAZARD_LENGTH) {
            throw RejectedWriteException()
        }
        if (cleanDescription.length > MAX_NOTE_LENGTH) {
            throw RejectedWriteException()
        }
        val storedDirection = if (category == CATEGORY_OBSTACLE_ON_PATH) {
            DIRECTION_UNKNOWN
        } else {
            direction
        }
        if (storedDirection != DIRECTION_UNKNOWN &&
            storedDirection != DIRECTION_STANDING &&
            storedDirection !in SIGHTING_DIRECTIONS
        ) throw RejectedWriteException()
        val minutes = readExpirationMinutes()
        val now = Timestamp.now()
        if (recentCount(now) >= SIGHTINGS_PER_HOUR) {
            throw RateLimitException()
        }
        val sightingId = installationId + "_" + UUID.randomUUID().toString().replace("-", "")
        try {
            ensureWatchProof(firestore, installationId, watchProof)
        } catch (error: FirebaseFirestoreException) {
            if (error.code != FirebaseFirestoreException.Code.PERMISSION_DENIED) {
                throw error
            }
        }
        issue(sightingId, now)
        val expiresAt = Timestamp(now.seconds + minutes * 60, now.nanoseconds)
        val payload = mapOf(
            "id" to sightingId,
            "workspaceId" to WORKSPACE_ID,
            "category" to category,
            "latitude" to latitude,
            "longitude" to longitude,
            "observedAt" to now,
            "reportedAt" to now,
            "expiresAt" to expiresAt,
            "description" to cleanDescription,
            "direction" to storedDirection,
        )
        try {
            firestore.collection(SIGHTINGS).document(sightingId).set(payload).await()
        } catch (error: FirebaseFirestoreException) {
            throw RejectedWriteException()
        } catch (error: FirebaseNetworkException) {
            throw error
        }
        return SubmittedSighting(sightingId = sightingId, expiresAt = expiresAt)
    }

    private fun activeQuery(): Query {
        return firestore.collection(SIGHTINGS)
            .whereEqualTo("workspaceId", WORKSPACE_ID)
            .whereGreaterThan("expiresAt", Timestamp.now())
    }

    private suspend fun readExpirationMinutes(): Long {
        val snapshot = firestore.collection(WORKSPACES).document(WORKSPACE_ID).get(Source.SERVER).await()
        val minutes = snapshot.getLong("expirationMinutes")
        if (!snapshot.exists() || minutes == null) {
            throw WorkspaceMissingException()
        }
        if (minutes != SIGHTING_LIFETIME_MINUTES) {
            throw RejectedWriteException()
        }
        return minutes
    }

    private suspend fun recentCount(now: Timestamp): Int {
        val snapshot = firestore.collection(INSTALLATIONS).document(installationId).get().await()
        if (!snapshot.exists()) {
            return 0
        }
        val ats = snapshot.get("ats") as? List<*> ?: return 0
        return ats.count { stamp ->
            stamp is Timestamp && now.toDate().time - stamp.toDate().time < WINDOW_MILLIS
        }
    }

    private suspend fun issue(sightingId: String, now: Timestamp) {
        val ref = firestore.collection(INSTALLATIONS).document(installationId)
        try {
            firestore.runTransaction { transaction ->
                val snapshot = transaction.get(ref)
                val oldIds = (snapshot.get("ids") as? List<*>)?.filterIsInstance<String>().orEmpty()
                val oldAts = (snapshot.get("ats") as? List<*>)?.filterIsInstance<Timestamp>().orEmpty()
                val kept = oldIds.zip(oldAts).filter { (_, stamp) ->
                    now.toDate().time - stamp.toDate().time < WINDOW_MILLIS
                }
                if (kept.size >= SIGHTINGS_PER_HOUR) {
                    throw RateLimitException()
                }
                transaction.set(
                    ref,
                    mapOf(
                        "ids" to kept.map { it.first } + sightingId,
                        "ats" to kept.map { it.second } + now,
                    ),
                )
            }.await()
        } catch (error: FirebaseFirestoreException) {
            if (error.code == FirebaseFirestoreException.Code.PERMISSION_DENIED) {
                throw RejectedWriteException()
            }
            throw error
        }
    }

    private fun com.google.firebase.firestore.DocumentSnapshot.toSighting(): Sighting? {
        val id = getString("id") ?: this.id
        val latitude = getDouble("latitude") ?: return null
        val longitude = getDouble("longitude") ?: return null
        val submittedAt = getTimestamp("reportedAt") ?: return null
        val expiresAt = getTimestamp("expiresAt") ?: return null
        if (expiresAt.toDate().time <= System.currentTimeMillis()) {
            return null
        }
        return Sighting(
            id = id,
            category = getString("category")?.takeIf {
                it in setOf(
                    CATEGORY_WILD_BOAR,
                    CATEGORY_MISSING_DOG,
                    CATEGORY_DOG_WITHOUT_LEASH,
                    CATEGORY_OBSTACLE_ON_PATH,
                    CATEGORY_OTHER_DANGERS,
                )
            } ?: return null,
            latitude = latitude,
            longitude = longitude,
            submittedAt = submittedAt,
            expiresAt = expiresAt,
            description = getString("description").orEmpty(),
            direction = getString("direction") ?: DIRECTION_UNKNOWN,
        )
    }

    private companion object {
        const val WORKSPACES = "workspaces"
        const val SIGHTINGS = "sightings"
        const val INSTALLATIONS = "installations"
    }
}
