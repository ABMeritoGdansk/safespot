package pl.safespot.data

import android.Manifest
import android.annotation.SuppressLint
import android.app.Application
import android.content.pm.PackageManager
import android.os.SystemClock
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.tasks.await

class DeviceLocation(private val app: Application) {
    private val client = LocationServices.getFusedLocationProviderClient(app)

    fun hasPermission(): Boolean {
        val fine = ContextCompat.checkSelfPermission(
            app,
            Manifest.permission.ACCESS_FINE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        val coarse = ContextCompat.checkSelfPermission(
            app,
            Manifest.permission.ACCESS_COARSE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        return fine || coarse
    }

    @SuppressLint("MissingPermission")
    suspend fun current(): GeoPoint? {
        if (!hasPermission()) {
            return null
        }
        val cancellation = CancellationTokenSource()
        val fresh = try {
            withTimeoutOrNull(8_000) {
                client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cancellation.token).await()
            }
        } catch (error: CancellationException) {
            throw error
        } catch (_: Exception) {
            null
        } finally {
            cancellation.cancel()
        }
        val location = fresh ?: try {
            withTimeoutOrNull(2_000) { client.lastLocation.await() }
        } catch (error: CancellationException) {
            throw error
        } catch (_: Exception) {
            null
        }
        return location?.takeIf {
            // Never turn an arbitrarily old lastLocation into a new sighting.
            SystemClock.elapsedRealtimeNanos() - it.elapsedRealtimeNanos in 0..30_000_000_000L
        }?.let { GeoPoint(it.latitude, it.longitude) }
    }
}
