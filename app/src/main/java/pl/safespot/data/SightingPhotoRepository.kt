package pl.safespot.data

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.google.firebase.Timestamp
import com.google.firebase.firestore.Blob
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class SightingPhotoRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
) {
    suspend fun upload(submittedSighting: SubmittedSighting, preparedPhoto: PreparedPhoto) {
        val payload = mapOf(
            "sightingId" to submittedSighting.sightingId,
            "image" to Blob.fromBytes(preparedPhoto.jpegBytes),
            "createdAt" to Timestamp.now(),
            "expiresAt" to submittedSighting.expiresAt,
        )
        firestore.collection(SIGHTING_PHOTOS)
            .document(submittedSighting.sightingId)
            .set(payload)
            .await()
    }

    suspend fun load(sightingId: String): Bitmap? {
        val snapshot = try {
            firestore.collection(SIGHTING_PHOTOS).document(sightingId).get().await()
        } catch (error: FirebaseFirestoreException) {
            if (error.code == FirebaseFirestoreException.Code.PERMISSION_DENIED) {
                return null
            }
            throw error
        }
        val jpegBytes = snapshot.getBlob("image")?.toBytes() ?: return null
        return withContext(Dispatchers.Default) {
            BitmapFactory.decodeByteArray(jpegBytes, 0, jpegBytes.size)
        }
    }

    private companion object {
        const val SIGHTING_PHOTOS = "sightingPhotos"
    }
}
