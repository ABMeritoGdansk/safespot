package pl.safespot.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import java.io.ByteArrayOutputStream
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ReportPhotoPreparer(private val context: Context) {

    suspend fun prepare(photoUri: Uri): PreparedPhoto? = withContext(Dispatchers.IO) {
        try {
            val decodedBitmap = decodeDownsampled(photoUri) ?: return@withContext null
            val rotationDegrees = readRotationDegrees(photoUri)
            compressUnderLimit(decodedBitmap, rotationDegrees)
        } catch (error: IOException) {
            null
        } catch (error: SecurityException) {
            null
        }
    }

    private fun decodeDownsampled(photoUri: Uri): Bitmap? {
        val boundsOptions = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        val boundsStream = context.contentResolver.openInputStream(photoUri) ?: return null
        boundsStream.use { inputStream -> BitmapFactory.decodeStream(inputStream, null, boundsOptions) }
        if (boundsOptions.outWidth <= 0 || boundsOptions.outHeight <= 0) {
            return null
        }
        val decodeOptions = BitmapFactory.Options().apply {
            inSampleSize = PhotoSizing.sampleSizeFor(
                boundsOptions.outWidth,
                boundsOptions.outHeight,
                PhotoSizing.longestSideSteps.first(),
            )
        }
        val decodeStream = context.contentResolver.openInputStream(photoUri) ?: return null
        return decodeStream.use { inputStream -> BitmapFactory.decodeStream(inputStream, null, decodeOptions) }
    }

    private fun readRotationDegrees(photoUri: Uri): Int {
        val orientation = try {
            context.contentResolver.openInputStream(photoUri)?.use { inputStream ->
                ExifInterface(inputStream).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL,
                )
            } ?: ExifInterface.ORIENTATION_NORMAL
        } catch (error: IOException) {
            ExifInterface.ORIENTATION_NORMAL
        }
        return when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90
            ExifInterface.ORIENTATION_ROTATE_180 -> 180
            ExifInterface.ORIENTATION_ROTATE_270 -> 270
            else -> 0
        }
    }

    private fun compressUnderLimit(decodedBitmap: Bitmap, rotationDegrees: Int): PreparedPhoto? {
        for (longestSide in PhotoSizing.longestSideSteps) {
            val scaledBitmap = scaleAndRotate(decodedBitmap, rotationDegrees, longestSide)
            for (jpegQuality in PhotoSizing.jpegQualitySteps) {
                val jpegBytes = encodeJpeg(scaledBitmap, jpegQuality)
                if (PhotoSizing.fitsByteLimit(jpegBytes.size)) {
                    return PreparedPhoto(jpegBytes = jpegBytes, previewBitmap = scaledBitmap)
                }
            }
        }
        return null
    }

    private fun scaleAndRotate(sourceBitmap: Bitmap, rotationDegrees: Int, longestSide: Int): Bitmap {
        val scaleFactor = PhotoSizing.scaleFactorFor(sourceBitmap.width, sourceBitmap.height, longestSide)
        if (scaleFactor == 1f && rotationDegrees == 0) {
            return sourceBitmap
        }
        val transformation = Matrix().apply {
            postScale(scaleFactor, scaleFactor)
            postRotate(rotationDegrees.toFloat())
        }
        return Bitmap.createBitmap(
            sourceBitmap,
            0,
            0,
            sourceBitmap.width,
            sourceBitmap.height,
            transformation,
            true,
        )
    }

    private fun encodeJpeg(bitmap: Bitmap, jpegQuality: Int): ByteArray {
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, jpegQuality, outputStream)
        return outputStream.toByteArray()
    }
}
