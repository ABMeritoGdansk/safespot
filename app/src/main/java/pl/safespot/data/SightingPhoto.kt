package pl.safespot.data

import android.graphics.Bitmap

class PreparedPhoto(
    val jpegBytes: ByteArray,
    val previewBitmap: Bitmap,
)

sealed interface SightingPhotoState {
    val sightingId: String

    class Loaded(
        override val sightingId: String,
        val photoBitmap: Bitmap,
    ) : SightingPhotoState

    class Failed(
        override val sightingId: String,
    ) : SightingPhotoState
}
