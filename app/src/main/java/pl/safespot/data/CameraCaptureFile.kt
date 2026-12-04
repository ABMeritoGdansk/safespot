package pl.safespot.data

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

object CameraCaptureFile {
    private const val PHOTOS_DIRECTORY = "photos"
    private const val CAPTURE_FILE_NAME = "capture.jpg"
    private const val AUTHORITY_SUFFIX = ".photos"

    fun createUri(context: Context): Uri {
        val photosDirectory = File(context.cacheDir, PHOTOS_DIRECTORY)
        photosDirectory.mkdirs()
        val captureFile = File(photosDirectory, CAPTURE_FILE_NAME)
        return FileProvider.getUriForFile(context, context.packageName + AUTHORITY_SUFFIX, captureFile)
    }
}
