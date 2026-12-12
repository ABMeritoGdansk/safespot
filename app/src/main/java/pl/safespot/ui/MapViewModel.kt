package pl.safespot.ui

import android.Manifest
import android.app.Application
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.tasks.await
import pl.safespot.R
import pl.safespot.data.CATEGORY_DOG_WITHOUT_LEASH
import pl.safespot.data.CATEGORY_MISSING_DOG
import pl.safespot.data.CATEGORY_OBSTACLE_ON_PATH
import pl.safespot.data.CATEGORY_OTHER_DANGERS
import pl.safespot.data.CATEGORY_WILD_BOAR
import pl.safespot.data.DIRECTION_UNKNOWN
import pl.safespot.data.MAX_OTHER_HAZARD_LENGTH
import pl.safespot.data.DeviceLocation
import pl.safespot.data.GeoPoint
import pl.safespot.data.GdanskBoundary
import pl.safespot.data.InstallationIdStore
import pl.safespot.data.PreparedPhoto
import pl.safespot.data.ReportPhotoPreparer
import pl.safespot.data.RateLimitException
import pl.safespot.data.RejectedWriteException
import pl.safespot.data.Sighting
import pl.safespot.data.activeSightings
import pl.safespot.data.SightingRepository
import pl.safespot.data.SightingPhotoRepository
import pl.safespot.data.SightingPhotoState
import pl.safespot.data.SubmittedSighting
import pl.safespot.data.QuietHours
import pl.safespot.data.WatchPreference
import pl.safespot.data.WatchRepository
import pl.safespot.data.WorkspaceRepository
import pl.safespot.data.WorkspaceMissingException
import pl.safespot.data.MAX_NOTE_LENGTH

enum class AppSheet {
    Profile,
    Types,
    Add,
    Settings,
}

val availableCategories: Set<String> = setOf(CATEGORY_WILD_BOAR,
    CATEGORY_MISSING_DOG,
    CATEGORY_DOG_WITHOUT_LEASH,
    CATEGORY_OBSTACLE_ON_PATH,
    CATEGORY_OTHER_DANGERS
)

data class MapUiState(
    val sightings: List<Sighting> = emptyList(),
    val message: String? = null,
    val submitting: Boolean = false,
    val selectedCategory: String? = CATEGORY_WILD_BOAR,
    val description: String = "",
    val visibleCategories: Set<String> = setOf(CATEGORY_WILD_BOAR,
        CATEGORY_MISSING_DOG,
        CATEGORY_DOG_WITHOUT_LEASH,
        CATEGORY_OBSTACLE_ON_PATH,
        CATEGORY_OTHER_DANGERS
    ),
    val sheet: AppSheet? = null,
    val openSighting: Sighting? = null,
    val mapLoaded: Boolean = false,
    val locationGranted: Boolean = false,
    val userLocation: GeoPoint? = null,
    val centerOnUser: Int = 0,
    val showCity: Boolean = false,
    val requestPermission: Int = 0,
    val requestNotification: Int = 0,
    val watchEnabled: Boolean = false,
    val watchRadiusMeters: Int = WatchPreference.DEFAULT_RADIUS,
    val watchCenter: GeoPoint? = null,
    val watchSaving: Boolean = false,
    val pendingWatch: Boolean = false,
    val quietHoursEnabled: Boolean = false,
    val quietHours: QuietHours = QuietHours.DEFAULT,
    val grantName: String? = null,
    val selectedDirection: String = DIRECTION_UNKNOWN,
    val reportPhoto: PreparedPhoto? = null,
    val preparingPhoto: Boolean = false,
    val openSightingPhoto: SightingPhotoState? = null,
)

class MapViewModel(application: Application) : AndroidViewModel(application) {
    val boundary: GdanskBoundary = GdanskBoundary.load(application)
    private val installation = InstallationIdStore(application)
    private val installationId = installation.get()
    private val watchProof = installation.getSecret()
    private val repository = SightingRepository(
        installationId = installationId,
        watchProof = watchProof,
    )
    private val deviceLocation = DeviceLocation(application)
    private val watchPreference = WatchPreference(application)
    private val watchRepository = WatchRepository(installationId, watchProof)
    private val workspaceRepository = WorkspaceRepository()
    private val photoRepository = SightingPhotoRepository()
    private val photoPreparer = ReportPhotoPreparer(application)
    private val _state = MutableStateFlow(MapUiState())
    val state: StateFlow<MapUiState> = _state
    private var registration: ListenerRegistration? = null
    private var workspaceRegistration: ListenerRegistration? = null
    private var radiusJob: Job? = null
    private var quietHoursJob: Job? = null
    private var photoPrepareJob: Job? = null
    private var photoLoadJob: Job? = null
    private val watchLock = Mutex()

    init {
        val saved = watchPreference.read()
        _state.value = MapUiState(
            watchEnabled = saved.enabled,
            watchRadiusMeters = saved.radiusMeters,
            watchCenter = saved.center,
            quietHoursEnabled = saved.quietHoursEnabled,
            quietHours = saved.quietHours,
        )
        registration = repository.listen(
            onSightings = { sightings -> _state.update { it.copy(sightings = sightings) } },
            onError = { error -> _state.update { it.copy(message = messageFor(error)) } },
        )
        workspaceRegistration = workspaceRepository.listenGrantName { grantName ->
            _state.update { current -> current.copy(grantName = grantName) }
        }
        // Firestore does not re-emit a snapshot just because expiresAt passes.
        viewModelScope.launch {
            while (true) {
                delay(1_000)
                _state.update { current ->
                    val active = activeSightings(current.sightings, System.currentTimeMillis())
                    current.copy(
                        sightings = active,
                        openSighting = current.openSighting?.takeIf { selected ->
                            active.any { it.id == selected.id }
                        },
                    )
                }
            }
        }
        val center = saved.center
        if (saved.enabled && center != null) {
            viewModelScope.launch {
                saveWatch(center, saved.radiusMeters, enabled = true, announceError = false)
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            try {
                val sightings = repository.refresh()
                _state.update { it.copy(sightings = sightings, message = null) }
            } catch (error: Exception) {
                _state.update { it.copy(message = messageFor(error)) }
            }
        }
    }

    fun onLocationPermission(granted: Boolean) {
        val pending = _state.value.pendingWatch
        _state.update { it.copy(locationGranted = granted, showCity = !granted) }
        if (granted) {
            fetchLocation()
            if (pending) {
                continueEnableWatch()
            }
        } else {
            val app = getApplication<Application>()
            val text = if (pending) R.string.watch_needs_location else R.string.location_denied
            _state.update { it.copy(pendingWatch = false, message = app.getString(text)) }
        }
    }

    fun onNotificationPermission(granted: Boolean) {
        if (!_state.value.pendingWatch) {
            return
        }
        if (!granted) {
            val app = getApplication<Application>()
            _state.update {
                it.copy(
                    pendingWatch = false,
                    message = app.getString(R.string.watch_notifications_denied),
                )
            }
            return
        }
        continueEnableWatch()
    }

    fun setWatchEnabled(enabled: Boolean) {
        if (enabled) {
            _state.update { it.copy(pendingWatch = true) }
            if (!notificationsAllowed()) {
                _state.update { it.copy(requestNotification = it.requestNotification + 1) }
                return
            }
            continueEnableWatch()
            return
        }
        radiusJob?.cancel()
        viewModelScope.launch {
            _state.update { it.copy(watchSaving = true, pendingWatch = false) }
            val removed = removeWatch()
            if (!removed) {
                _state.update { it.copy(watchSaving = false) }
            }
        }
    }

    fun setWatchRadius(meters: Int) {
        val snapped = (meters / 100 * 100).coerceIn(WatchPreference.MIN_RADIUS, WatchPreference.MAX_RADIUS)
        _state.update { it.copy(watchRadiusMeters = snapped) }
        val center = _state.value.watchCenter ?: return
        if (!_state.value.watchEnabled) {
            watchPreference.write(false, snapped, center)
            return
        }
        radiusJob?.cancel()
        radiusJob = viewModelScope.launch {
            delay(400)
            saveWatch(center, snapped, enabled = true, announceError = true)
        }
    }

    fun setQuietHoursEnabled(enabled: Boolean) {
        _state.update { current -> current.copy(quietHoursEnabled = enabled) }
        storeQuietHours()
    }

    fun shiftQuietHoursStart(step: Int) {
        _state.update { current ->
            val shiftedStart = QuietHours.shiftHour(current.quietHours.startHour, step)
            current.copy(quietHours = current.quietHours.copy(startHour = shiftedStart))
        }
        storeQuietHours()
    }

    fun shiftQuietHoursEnd(step: Int) {
        _state.update { current ->
            val shiftedEnd = QuietHours.shiftHour(current.quietHours.endHour, step)
            current.copy(quietHours = current.quietHours.copy(endHour = shiftedEnd))
        }
        storeQuietHours()
    }

    fun moveWatchToMyLocation() {
        if (!_state.value.watchEnabled) {
            return
        }
        if (!deviceLocation.hasPermission()) {
            _state.update { it.copy(pendingWatch = true, requestPermission = it.requestPermission + 1) }
            return
        }
        continueEnableWatch()
    }

    fun myLocation() {
        if (!deviceLocation.hasPermission()) {
            _state.update { it.copy(requestPermission = it.requestPermission + 1) }
            return
        }
        _state.update { it.copy(locationGranted = true) }
        fetchLocation()
    }

    private fun fetchLocation() {
        viewModelScope.launch {
            val point = deviceLocation.current()
            val app = getApplication<Application>()
            _state.update {
                if (point == null) {
                    it.copy(showCity = true, message = app.getString(R.string.location_unavailable))
                } else {
                    it.copy(userLocation = point, centerOnUser = it.centerOnUser + 1, showCity = false)
                }
            }
        }
    }

    fun onMapLoaded() {
        _state.update { it.copy(mapLoaded = true, message = clearMapFailure(it.message)) }
    }

    fun onMapFailed(text: String) {
        _state.update { state ->
            if (state.mapLoaded) state else state.copy(message = text)
        }
    }

    fun openSheet(sheet: AppSheet) {
        _state.update {
            it.copy(
                sheet = sheet,
                selectedCategory = if (sheet == AppSheet.Add) CATEGORY_WILD_BOAR else it.selectedCategory,
                description = if (sheet == AppSheet.Add) "" else it.description,
                openSighting = if (sheet == AppSheet.Add) null else it.openSighting,
            )
        }
        if (sheet == AppSheet.Add) myLocation()
    }

    fun closeSheet() {
        if (_state.value.sheet == AppSheet.Add) {
            photoPrepareJob?.cancel()
        }
        _state.update {
            if (it.sheet == AppSheet.Add) {
                it.copy(
                    sheet = null,
                    selectedCategory = CATEGORY_WILD_BOAR,
                    selectedDirection = DIRECTION_UNKNOWN,
                    description = "",
                    message = null,
                    reportPhoto = null,
                    preparingPhoto = false,
                )
            } else {
                it.copy(sheet = null, message = null)
            }
        }
    }

    fun setCategoryVisible(category: String, visible: Boolean) {
        if (category !in availableCategories) {
            return
        }
        _state.update {
            val next = if (visible) it.visibleCategories + category else it.visibleCategories - category
            val open = it.openSighting
            val keepOpen = open != null && open.category in next
            it.copy(visibleCategories = next, openSighting = if (keepOpen) open else null)
        }
    }

    fun selectCategory(category: String) {
        if (category !in availableCategories) {
            return
        }
        _state.update {
            it.copy(
                selectedCategory = category,
                description = "",
                selectedDirection = if (category == CATEGORY_OBSTACLE_ON_PATH) DIRECTION_UNKNOWN else it.selectedDirection,
                openSighting = null,
            )
        }
        // Reacquire location when opening a report, including after moving.
        myLocation()
    }

    fun setDescription(value: String) {
        _state.update { it.copy(description = value) }
    }

    fun openSighting(sighting: Sighting) {
        _state.update { current -> current.copy(openSighting = sighting, openSightingPhoto = null) }
        loadPhoto(sighting.id)
    }

    fun closeSighting() {
        photoLoadJob?.cancel()
        _state.update { current -> current.copy(openSighting = null, openSightingPhoto = null) }
    }

    fun onPhotoChosen(photoUri: Uri) {
        val application = getApplication<Application>()
        photoPrepareJob?.cancel()
        photoPrepareJob = viewModelScope.launch {
            _state.update { current -> current.copy(preparingPhoto = true, message = null) }
            val preparedPhoto = photoPreparer.prepare(photoUri)
            _state.update { current ->
                if (preparedPhoto == null) {
                    current.copy(
                        preparingPhoto = false,
                        message = application.getString(R.string.photo_prepare_failed),
                    )
                } else {
                    current.copy(preparingPhoto = false, reportPhoto = preparedPhoto)
                }
            }
        }
    }

    fun removePhoto() {
        photoPrepareJob?.cancel()
        _state.update { current -> current.copy(reportPhoto = null, preparingPhoto = false) }
    }

    fun onCameraUnavailable() {
        val application = getApplication<Application>()
        _state.update { current ->
            current.copy(message = application.getString(R.string.photo_camera_unavailable))
        }
    }

    fun dismissMessage() {
        _state.update { it.copy(message = null) }
    }

    fun selectDirection(direction: String) {
        _state.update { it.copy(selectedDirection = direction) }
    }

    fun submit() {
        val category = _state.value.selectedCategory ?: return
        val description = _state.value.description.trim()
        if (_state.value.submitting) return
        if (_state.value.preparingPhoto) return
        val app = getApplication<Application>()
        if (category == CATEGORY_OTHER_DANGERS && description.isEmpty()) {
            _state.update { it.copy(message = app.getString(R.string.other_hazard_required)) }
            return
        }
        if (description.length > MAX_NOTE_LENGTH) {
            _state.update { it.copy(message = app.getString(R.string.note_too_long)) }
            return
        }
        if (_state.value.submitting) return
        if (!deviceLocation.hasPermission()) {
            _state.update {
                it.copy(userLocation = null, requestPermission = it.requestPermission + 1)
            }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(submitting = true) }
            try {
                val point = deviceLocation.current()
                if (point == null || !deviceLocation.hasPermission()) {
                    _state.update {
                        it.copy(submitting = false, userLocation = null,
                            message = app.getString(R.string.location_unavailable))
                    }
                    return@launch
                }
                _state.update { it.copy(userLocation = point, centerOnUser = it.centerOnUser + 1) }
                if (!boundary.contains(point.latitude, point.longitude)) {
                    _state.update { it.copy(submitting = false, message = app.getString(R.string.outside)) }
                    return@launch
                }
                val direction = if (category == CATEGORY_OBSTACLE_ON_PATH) {
                    DIRECTION_UNKNOWN
                } else {
                    _state.value.selectedDirection
                }
                val submittedSighting = repository.submit(
                    point.latitude,
                    point.longitude,
                    category,
                    description,
                    direction,
                )
                val photoToUpload = _state.value.reportPhoto
                val savedMessage = if (photoToUpload == null) R.string.saved else R.string.saved_photo_uploading
                _state.update {
                    it.copy(
                        submitting = false,
                        selectedCategory = CATEGORY_WILD_BOAR,
                        selectedDirection = DIRECTION_UNKNOWN,
                        description = "",
                        sheet = null,
                        reportPhoto = null,
                        message = app.getString(savedMessage),
                    )
                }
                if (photoToUpload != null) {
                    uploadPhoto(submittedSighting, photoToUpload)
                }
            } catch (error: Exception) {
                _state.update { it.copy(submitting = false, message = messageFor(error)) }
            }
        }
    }

    private fun uploadPhoto(submittedSighting: SubmittedSighting, preparedPhoto: PreparedPhoto) {
        val application = getApplication<Application>()
        viewModelScope.launch {
            val resultMessage = try {
                photoRepository.upload(submittedSighting, preparedPhoto)
                application.getString(R.string.photo_uploaded)
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (error: Exception) {
                application.getString(R.string.photo_upload_failed)
            }
            _state.update { current -> current.copy(message = resultMessage) }
        }
    }

    private fun loadPhoto(sightingId: String) {
        photoLoadJob?.cancel()
        photoLoadJob = viewModelScope.launch {
            val photoState: SightingPhotoState? = try {
                photoRepository.load(sightingId)?.let { photoBitmap ->
                    SightingPhotoState.Loaded(sightingId = sightingId, photoBitmap = photoBitmap)
                }
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (error: Exception) {
                SightingPhotoState.Failed(sightingId = sightingId)
            }
            _state.update { current ->
                if (current.openSighting?.id == sightingId) {
                    current.copy(openSightingPhoto = photoState)
                } else {
                    current
                }
            }
        }
    }

    override fun onCleared() {
        radiusJob?.cancel()
        registration?.remove()
        workspaceRegistration?.remove()
    }

    private fun notificationsAllowed(): Boolean {
        if (Build.VERSION.SDK_INT < 33) {
            return true
        }
        return ContextCompat.checkSelfPermission(
            getApplication(),
            Manifest.permission.POST_NOTIFICATIONS,
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun continueEnableWatch() {
        if (!deviceLocation.hasPermission()) {
            _state.update { it.copy(requestPermission = it.requestPermission + 1) }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(watchSaving = true) }
            val point = deviceLocation.current()
            val app = getApplication<Application>()
            if (point == null) {
                _state.update {
                    it.copy(
                        watchSaving = false,
                        pendingWatch = false,
                        message = app.getString(R.string.location_unavailable),
                    )
                }
                return@launch
            }
            if (!boundary.contains(point.latitude, point.longitude)) {
                _state.update {
                    it.copy(
                        watchSaving = false,
                        pendingWatch = false,
                        message = app.getString(R.string.outside),
                    )
                }
                return@launch
            }
            _state.update {
                it.copy(userLocation = point, centerOnUser = it.centerOnUser + 1, showCity = false)
            }
            saveWatch(point, _state.value.watchRadiusMeters, enabled = true, announceError = true)
        }
    }

    private fun storeQuietHours() {
        val current = _state.value
        watchPreference.writeQuietHours(current.quietHoursEnabled, current.quietHours)
        val center = current.watchCenter ?: return
        if (!current.watchEnabled) {
            return
        }
        quietHoursJob?.cancel()
        quietHoursJob = viewModelScope.launch {
            delay(400)
            saveWatch(center, _state.value.watchRadiusMeters, enabled = true, announceError = true)
        }
    }

    private fun activeQuietHours(state: MapUiState): QuietHours? =
        state.quietHours.takeIf { chosenHours -> state.quietHoursEnabled && !chosenHours.isEmpty }

    private suspend fun removeWatch(): Boolean {
        return watchLock.withLock {
            try {
                watchRepository.delete()
                val current = _state.value
                watchPreference.write(false, current.watchRadiusMeters, current.watchCenter)
                _state.update {
                    it.copy(watchEnabled = false, watchSaving = false, pendingWatch = false)
                }
                true
            } catch (error: Exception) {
                _state.update { state ->
                    state.copy(
                        watchSaving = false,
                        pendingWatch = false,
                        message = messageFor(error),
                    )
                }
                false
            }
        }
    }

    private suspend fun saveWatch(
        center: GeoPoint,
        radiusMeters: Int,
        enabled: Boolean,
        announceError: Boolean,
    ): Boolean {
        return watchLock.withLock {
            try {
            val token = FirebaseMessaging.getInstance().token.await()
            watchRepository.save(
                enabled = enabled,
                token = token,
                latitude = center.latitude,
                longitude = center.longitude,
                radiusMeters = radiusMeters,
                quietHours = activeQuietHours(_state.value),
            )
            watchPreference.write(enabled, radiusMeters, center)
            _state.update {
                it.copy(
                    watchEnabled = enabled,
                    watchRadiusMeters = radiusMeters,
                    watchCenter = center,
                    watchSaving = false,
                    pendingWatch = false,
                )
            }
                true
            } catch (error: Exception) {
                _state.update { state ->
                    state.copy(
                        watchSaving = false,
                        pendingWatch = false,
                        message = if (announceError) messageFor(error) else state.message,
                    )
                }
                false
            }
        }
    }

    private fun messageFor(error: Exception): String {
        val app = getApplication<Application>()
        return when (error) {
            is RateLimitException -> app.getString(R.string.rate_limit)
            is WorkspaceMissingException -> app.getString(R.string.workspace_missing)
            is RejectedWriteException -> app.getString(R.string.write_rejected)
            is FirebaseNetworkException -> app.getString(R.string.network)
            is FirebaseFirestoreException -> when (error.code) {
                FirebaseFirestoreException.Code.PERMISSION_DENIED -> app.getString(R.string.write_rejected)
                FirebaseFirestoreException.Code.UNAVAILABLE -> app.getString(R.string.network)
                else -> app.getString(R.string.network)
            }
            else -> app.getString(R.string.network)
        }
    }

    private fun clearMapFailure(message: String?): String? {
        val failed = getApplication<Application>().getString(R.string.map_failed)
        return if (message == failed) null else message
    }
}
