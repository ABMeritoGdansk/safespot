package pl.safespot.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.tasks.await

internal suspend fun ensureWatchProof(
    firestore: FirebaseFirestore,
    installationId: String,
    secret: String,
) {
    try {
        firestore.collection(WATCH_PROOFS).document(installationId)
            .set(mapOf("secret" to secret))
            .await()
    } catch (error: FirebaseFirestoreException) {
        if (error.code != FirebaseFirestoreException.Code.PERMISSION_DENIED) {
            throw error
        }
    }
}

internal const val WATCH_PROOFS = "watchProofs"
