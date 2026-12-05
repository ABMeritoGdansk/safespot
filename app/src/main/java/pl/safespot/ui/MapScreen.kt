package pl.safespot.ui

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.core.content.ContextCompat
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.util.Locale
import kotlinx.coroutines.delay
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.CameraUpdate
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.interaction.ClickResult
import org.maplibre.compose.layers.CircleLayer
import org.maplibre.compose.layers.FillLayer
import org.maplibre.compose.layers.LineLayer
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.RenderStats
import org.maplibre.compose.map.rememberMapState
import org.maplibre.compose.overlay.MapOverlay
import org.maplibre.compose.overlay.include
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.style.BaseStyle
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.spatialk.geojson.Position
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import pl.safespot.R
import pl.safespot.data.CATEGORY_WILD_BOAR
import pl.safespot.data.MAX_OTHER_HAZARD_LENGTH
import pl.safespot.data.CATEGORY_MISSING_DOG
import pl.safespot.data.CATEGORY_DOG_WITHOUT_LEASH
import pl.safespot.data.CATEGORY_OBSTACLE_ON_PATH
import pl.safespot.data.CATEGORY_OTHER_DANGERS
import pl.safespot.data.CameraCaptureFile
import pl.safespot.data.GeoPoint
import pl.safespot.data.QuietHours
import pl.safespot.data.Sighting
import pl.safespot.data.SightingPhotoState
import pl.safespot.data.categoryLabel
import pl.safespot.data.formatHour
import pl.safespot.data.formatSubmitted
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import pl.safespot.data.DIRECTION_STANDING
import pl.safespot.data.DIRECTION_UNKNOWN
import pl.safespot.data.directionLabel
import pl.safespot.data.MAX_NOTE_LENGTH

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(viewModel: MapViewModel, onInfo: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val mapFailed = stringResource(R.string.map_failed)
    val context = LocalContext.current
    val locationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
    ) { granted ->
        val allowed = granted[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            granted[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        viewModel.onLocationPermission(allowed)
    }

    LaunchedEffect(Unit) {
        val fine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        val coarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        if (fine || coarse) {
            viewModel.onLocationPermission(true)
        } else {
            locationPermission.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                ),
            )
        }
    }

    val notificationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        viewModel.onNotificationPermission(granted)
    }

    var cameraCaptureUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    val takePicture = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture(),
    ) { pictureSaved ->
        val capturedUri = cameraCaptureUri
        if (pictureSaved && capturedUri != null) {
            viewModel.onPhotoChosen(capturedUri)
        }
    }
    val pickPhoto = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia(),
    ) { pickedUri ->
        if (pickedUri != null) {
            viewModel.onPhotoChosen(pickedUri)
        }
    }

    LaunchedEffect(state.requestNotification) {
        if (state.requestNotification == 0 || Build.VERSION.SDK_INT < 33) {
            return@LaunchedEffect
        }
        notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
    }

    LaunchedEffect(state.requestPermission) {
        if (state.requestPermission == 0) {
            return@LaunchedEffect
        }
        locationPermission.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            ),
        )
    }

    LaunchedEffect(state.message, state.sheet) {
        val text = state.message ?: return@LaunchedEffect
        // A modal sheet covers the Scaffold snackbar. Keep its errors visible inside it.
        if (state.sheet != null) return@LaunchedEffect
        snackbar.showSnackbar(text)
        viewModel.dismissMessage()
    }

    LaunchedEffect(state.mapLoaded) {
        if (!state.mapLoaded) {
            delay(12_000)
            viewModel.onMapFailed(mapFailed)
        }
    }

    val shown = state.sightings.filter { it.category in state.visibleCategories }
    val boundaryJson = remember { boundaryGeoJson(viewModel.boundary.points) }
    val here = state.userLocation
    val chosen = state.selectedCategory.takeIf { state.sheet == AppSheet.Add }
    fun pointsFor(category: String): List<AreaPoint> = buildList {
        shown.filter { it.category == category }.forEach {
            add(AreaPoint(it.latitude, it.longitude))
        }
        if (here != null && chosen == category) {
            add(AreaPoint(here.latitude, here.longitude))
        }
    }
    val boarAreas = remember(shown, here, chosen, state.visibleCategories) {
        unionAreaGeoJson(pointsFor(CATEGORY_WILD_BOAR))
    }
    val missingDogAreas = remember(shown, here, chosen, state.visibleCategories) {
        unionAreaGeoJson(pointsFor(CATEGORY_MISSING_DOG))
    }
    val unleashedAreas = remember(shown, here, chosen, state.visibleCategories) {
        unionAreaGeoJson(pointsFor(CATEGORY_DOG_WITHOUT_LEASH))
    }
    val obstacleAreas = remember(shown, here, chosen, state.visibleCategories) {
        unionAreaGeoJson(pointsFor(CATEGORY_OBSTACLE_ON_PATH))
    }
    val otherAreas = remember(shown, here, chosen, state.visibleCategories) {
        unionAreaGeoJson(pointsFor(CATEGORY_OTHER_DANGERS))
    }
    val boarMarkers = remember(shown) {
        pointsGeoJson(shown.filter { it.category == CATEGORY_WILD_BOAR }.map {
            it.id to AreaPoint(it.latitude, it.longitude)
        })
    }
    val missingDogMarkers = remember(shown) {
        pointsGeoJson(shown.filter { it.category == CATEGORY_MISSING_DOG }.map {
            it.id to AreaPoint(it.latitude, it.longitude)
        })
    }
    val unleashedMarkers = remember(shown) {
        pointsGeoJson(shown.filter { it.category == CATEGORY_DOG_WITHOUT_LEASH }.map {
            it.id to AreaPoint(it.latitude, it.longitude)
        })
    }
    val obstacleMarkers = remember(shown) {
        pointsGeoJson(shown.filter { it.category == CATEGORY_OBSTACLE_ON_PATH }.map {
            it.id to AreaPoint(it.latitude, it.longitude)
        })
    }
    val otherMarkers = remember(shown) {
        pointsGeoJson(shown.filter { it.category == CATEGORY_OTHER_DANGERS }.map {
            it.id to AreaPoint(it.latitude, it.longitude)
        })
    }
    val userJson = if (here == null) {
        pointsGeoJson(emptyList())
    } else {
        pointsGeoJson(listOf("user" to AreaPoint(here.latitude, here.longitude)))
    }
    val arrowsJson = directionArrowsJson(shown)
    val mapState = rememberMapState(
        baseStyle = BaseStyle.Uri(OPENFREEMAP_LIBERTY),
        initialCameraPosition = CameraPosition(
            center = Position(latitude = GDANSK_LATITUDE, longitude = GDANSK_LONGITUDE),
            zoom = CITY_ZOOM,
        ),
    ) {
        val boundary = rememberGeoJsonSource(GeoJsonData.JsonString(boundaryJson))
        FillLayer(
            id = "gdansk-fill",
            source = boundary,
            color = const(Color(0xFF2E7D32)),
            opacity = const(0.2f),
        )
        LineLayer(
            id = "gdansk-line",
            source = boundary,
            color = const(Color(0xFF1B5E20)),
            width = const(2.dp),
        )
        val boarAreaSource = rememberGeoJsonSource(GeoJsonData.JsonString(boarAreas))
        FillLayer(id = "boar-area", source = boarAreaSource, color = const(Color(0xFFE65100)), opacity = const(0.20f))
        LineLayer(id = "boar-area-line", source = boarAreaSource, color = const(Color(0xFFE65100)), width = const(2.dp))
        val boarMarkerSource = rememberGeoJsonSource(GeoJsonData.JsonString(boarMarkers))
        CircleLayer(
            id = "boar-markers", source = boarMarkerSource, color = const(Color(0xFFE65100)),
            radius = const(8.dp), strokeColor = const(Color.White), strokeWidth = const(2.dp),
            hitPadding = 12.dp, onClick = { features ->
                val id = (features.firstOrNull()?.properties?.get("id") as? JsonPrimitive)?.contentOrNull
                shown.find { it.id == id }?.let(viewModel::openSighting)
                ClickResult.Consume
            },
        )

        val missingAreaSource = rememberGeoJsonSource(GeoJsonData.JsonString(missingDogAreas))
        FillLayer(id = "missing-area", source = missingAreaSource, color = const(Color(0xFF1565C0)), opacity = const(0.20f))
        LineLayer(id = "missing-area-line", source = missingAreaSource, color = const(Color(0xFF1565C0)), width = const(2.dp))
        val missingMarkerSource = rememberGeoJsonSource(GeoJsonData.JsonString(missingDogMarkers))
        CircleLayer(
            id = "missing-markers", source = missingMarkerSource, color = const(Color(0xFF1565C0)),
            radius = const(8.dp), strokeColor = const(Color.White), strokeWidth = const(2.dp),
            hitPadding = 12.dp, onClick = { features ->
                val id = (features.firstOrNull()?.properties?.get("id") as? JsonPrimitive)?.contentOrNull
                shown.find { it.id == id }?.let(viewModel::openSighting)
                ClickResult.Consume
            },
        )

        val unleashedAreaSource = rememberGeoJsonSource(GeoJsonData.JsonString(unleashedAreas))
        FillLayer(id = "unleashed-area", source = unleashedAreaSource, color = const(Color(0xFFF9A825)), opacity = const(0.20f))
        LineLayer(id = "unleashed-area-line", source = unleashedAreaSource, color = const(Color(0xFFF9A825)), width = const(2.dp))
        val unleashedMarkerSource = rememberGeoJsonSource(GeoJsonData.JsonString(unleashedMarkers))
        CircleLayer(
            id = "unleashed-markers", source = unleashedMarkerSource, color = const(Color(0xFFF9A825)),
            radius = const(8.dp), strokeColor = const(Color.White), strokeWidth = const(2.dp),
            hitPadding = 12.dp, onClick = { features ->
                val id = (features.firstOrNull()?.properties?.get("id") as? JsonPrimitive)?.contentOrNull
                shown.find { it.id == id }?.let(viewModel::openSighting)
                ClickResult.Consume
            },
        )

        val obstacleAreaSource = rememberGeoJsonSource(GeoJsonData.JsonString(obstacleAreas))
        FillLayer(id = "obstacle-area", source = obstacleAreaSource, color = const(Color(0xFF6A1B9A)), opacity = const(0.20f))
        LineLayer(id = "obstacle-area-line", source = obstacleAreaSource, color = const(Color(0xFF6A1B9A)), width = const(2.dp))
        val obstacleMarkerSource = rememberGeoJsonSource(GeoJsonData.JsonString(obstacleMarkers))
        CircleLayer(
            id = "obstacle-markers", source = obstacleMarkerSource, color = const(Color(0xFF6A1B9A)),
            radius = const(8.dp), strokeColor = const(Color.White), strokeWidth = const(2.dp),
            hitPadding = 12.dp, onClick = { features ->
                val id = (features.firstOrNull()?.properties?.get("id") as? JsonPrimitive)?.contentOrNull
                shown.find { it.id == id }?.let(viewModel::openSighting)
                ClickResult.Consume
            },
        )

        val otherAreaSource = rememberGeoJsonSource(GeoJsonData.JsonString(otherAreas))
        FillLayer(id = "other-area", source = otherAreaSource, color = const(Color(0xFFC62828)), opacity = const(0.20f))
        LineLayer(id = "other-area-line", source = otherAreaSource, color = const(Color(0xFFC62828)), width = const(2.dp))
        val otherMarkerSource = rememberGeoJsonSource(GeoJsonData.JsonString(otherMarkers))
        CircleLayer(
            id = "other-markers", source = otherMarkerSource, color = const(Color(0xFFC62828)),
            radius = const(8.dp), strokeColor = const(Color.White), strokeWidth = const(2.dp),
            hitPadding = 12.dp, onClick = { features ->
                val id = (features.firstOrNull()?.properties?.get("id") as? JsonPrimitive)?.contentOrNull
                shown.find { it.id == id }?.let(viewModel::openSighting)
                ClickResult.Consume
            },
        )
        val arrows = rememberGeoJsonSource(GeoJsonData.JsonString(arrowsJson))
        LineLayer(
            id = "direction-arrows",
            source = arrows,
            color = const(Color(0xFFB26A00)),
            width = const(3.dp),
        )
        val user = rememberGeoJsonSource(GeoJsonData.JsonString(userJson))
        CircleLayer(
            id = "user",
            source = user,
            color = const(Color(0xFF1565C0)),
            radius = const(7.dp),
            strokeColor = const(Color.White),
            strokeWidth = const(2.dp),
        )
    }
    LaunchedEffect(mapState) {
        mapState.events.collect { event ->
            when (event) {
                is MapEvent.StyleLoadFailed -> viewModel.onMapFailed(mapFailed)
                is MapEvent.FrameRendered -> {
                    if (event.stats?.mode == RenderStats.Mode.Full) viewModel.onMapLoaded()
                }
                MapEvent.Idle -> viewModel.onMapLoaded()
                else -> Unit
            }
        }
    }
    LaunchedEffect(state.mapLoaded, state.centerOnUser, state.showCity) {
        if (!state.mapLoaded) {
            return@LaunchedEffect
        }
        val user = state.userLocation
        if (state.centerOnUser > 0 && user != null) {
            mapState.animateCamera(
                update = CameraUpdate(
                    center = Position(latitude = user.latitude, longitude = user.longitude),
                    zoom = USER_ZOOM,
                ),
            )
        } else if (state.showCity) {
            mapState.animateCamera(
                update = CameraUpdate(
                    center = Position(latitude = GDANSK_LATITUDE, longitude = GDANSK_LONGITUDE),
                    zoom = CITY_ZOOM,
                ),
            )
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            BottomBar(
                onProfile = { viewModel.openSheet(AppSheet.Profile) },
                onTypes = { viewModel.openSheet(AppSheet.Types) },
                onAdd = { viewModel.openSheet(AppSheet.Add) },
                onInfo = onInfo,
                onSettings = { viewModel.openSheet(AppSheet.Settings) },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            Header(onMyLocation = viewModel::myLocation)
            Disclaimer()
            MaplibreMap(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                state = mapState,
            ) {
                include(MapOverlay.Default)
                OpenStreetMapCredit(
                    Modifier.align(Alignment.BottomCenter).padding(8.dp),
                )
            }
            val emptyText = when {
                state.visibleCategories.isEmpty() -> stringResource(R.string.empty_no_type)
                shown.isEmpty() && state.sightings.isNotEmpty() -> stringResource(R.string.empty_filter)
                shown.isEmpty() -> stringResource(R.string.empty_map)
                else -> null
            }
            if (emptyText != null) {
                Text(
                    text = emptyText,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            state.openSighting?.let { sighting ->
                DetailsCard(
                    sighting = sighting,
                    photoState = state.openSightingPhoto,
                    onClose = viewModel::closeSighting,
                )
            }
        }
    }

    val sheet = state.sheet
    if (sheet != null) {
        ModalBottomSheet(onDismissRequest = viewModel::closeSheet) {
            state.message?.let { message ->
                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                )
            }
            when (sheet) {
                AppSheet.Profile -> ProfileSheet(
                    watchEnabled = state.watchEnabled || state.pendingWatch,
                    watchSaving = state.watchSaving,
                    radiusMeters = state.watchRadiusMeters,
                    center = state.watchCenter,
                    onWatchEnabled = viewModel::setWatchEnabled,
                    onRadius = viewModel::setWatchRadius,
                    onMoveCenter = viewModel::moveWatchToMyLocation,
                    quietHoursEnabled = state.quietHoursEnabled,
                    quietHours = state.quietHours,
                    onQuietHoursEnabled = viewModel::setQuietHoursEnabled,
                    onShiftQuietStart = viewModel::shiftQuietHoursStart,
                    onShiftQuietEnd = viewModel::shiftQuietHoursEnd,
                )
                AppSheet.Types -> TypesSheet(
                    boar = CATEGORY_WILD_BOAR in state.visibleCategories,
                    onBoar = { viewModel.setCategoryVisible(CATEGORY_WILD_BOAR, it) },
                    missingDog = CATEGORY_MISSING_DOG in state.visibleCategories,
                    onMissingDog = { viewModel.setCategoryVisible(CATEGORY_MISSING_DOG, it) },
                    unleashedDog = CATEGORY_DOG_WITHOUT_LEASH in state.visibleCategories,
                    onUnleashedDog = { viewModel.setCategoryVisible(CATEGORY_DOG_WITHOUT_LEASH, it) },
                    obstacle = CATEGORY_OBSTACLE_ON_PATH in state.visibleCategories,
                    onObstacle = { viewModel.setCategoryVisible(CATEGORY_OBSTACLE_ON_PATH, it) },
                    other = CATEGORY_OTHER_DANGERS in state.visibleCategories,
                    onOther = { viewModel.setCategoryVisible(CATEGORY_OTHER_DANGERS, it) },
                )
                AppSheet.Add -> ReportBar(
                    selected = state.selectedCategory ?: CATEGORY_WILD_BOAR,
                    description = state.description,
                    selectedDirection = state.selectedDirection,
                    canSend = state.selectedCategory != null &&
                        state.userLocation != null &&
                        !state.submitting &&
                        !state.preparingPhoto &&
                        state.description.length <= MAX_NOTE_LENGTH &&
                        (state.selectedCategory != CATEGORY_OTHER_DANGERS ||
                            state.description.trim().length in 1..MAX_OTHER_HAZARD_LENGTH),
                    photoPreview = state.reportPhoto?.previewBitmap,
                    preparingPhoto = state.preparingPhoto,
                    onSelect = viewModel::selectCategory,
                    onDescriptionChange = viewModel::setDescription,
                    onSelectDirection = viewModel::selectDirection,
                    onSend = viewModel::submit,
                    onTakePhoto = {
                        val captureUri = CameraCaptureFile.createUri(context)
                        cameraCaptureUri = captureUri
                        try {
                            takePicture.launch(captureUri)
                        } catch (error: ActivityNotFoundException) {
                            viewModel.onCameraUnavailable()
                        }
                    },
                    onPickPhoto = {
                        pickPhoto.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                        )
                    },
                    onRemovePhoto = viewModel::removePhoto,
                )
                AppSheet.Settings -> SettingsSheet(onRefresh = viewModel::refresh)
            }
        }
    }
}

@Composable
private fun Header(onMyLocation: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(start = 16.dp, end = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge)
            Text(stringResource(R.string.workspace_name), style = MaterialTheme.typography.bodyMedium)
        }
        IconButton(onClick = onMyLocation) {
            Icon(
                painter = painterResource(R.drawable.ic_my_location),
                contentDescription = stringResource(R.string.my_location),
            )
        }
    }
}

@Composable
private fun BottomBar(
    onProfile: () -> Unit,
    onTypes: () -> Unit,
    onAdd: () -> Unit,
    onInfo: () -> Unit,
    onSettings: () -> Unit,
) {
    Surface(tonalElevation = 3.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BarItem(Icons.Filled.Person, R.string.profile, onProfile, Modifier.weight(1f))
            BarItem(Icons.Filled.Check, R.string.my_types, onTypes, Modifier.weight(1f))
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onAdd)
                    .padding(vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        Icons.Filled.Add,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                    )
                }
                Text(
                    text = stringResource(R.string.add),
                    style = MaterialTheme.typography.labelSmall,
                )
            }
            BarItem(
                painterResource(R.drawable.ic_info),
                R.string.info,
                onInfo,
                Modifier.weight(1f),
            )
            BarItem(Icons.Filled.Settings, R.string.settings, onSettings, Modifier.weight(1f))
        }
    }
}

@Composable
private fun BarItem(
    icon: ImageVector,
    label: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BarItem(label, onClick, modifier) {
        Icon(icon, contentDescription = null)
    }
}

@Composable
private fun BarItem(
    icon: Painter,
    label: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BarItem(label, onClick, modifier) {
        Icon(icon, contentDescription = null)
    }
}

@Composable
private fun BarItem(
    label: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: @Composable () -> Unit,
) {
    Column(
        modifier = modifier
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        icon()
        Text(stringResource(label), style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun ProfileSheet(
    watchEnabled: Boolean,
    watchSaving: Boolean,
    radiusMeters: Int,
    center: GeoPoint?,
    onWatchEnabled: (Boolean) -> Unit,
    onRadius: (Int) -> Unit,
    onMoveCenter: () -> Unit,
    quietHoursEnabled: Boolean,
    quietHours: QuietHours,
    onQuietHoursEnabled: (Boolean) -> Unit,
    onShiftQuietStart: (Int) -> Unit,
    onShiftQuietEnd: (Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .padding(start = 24.dp, end = 24.dp, bottom = 32.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(stringResource(R.string.profile), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(R.string.profile_body))
        Text(stringResource(R.string.data_notice), style = MaterialTheme.typography.bodySmall)
        Text(stringResource(R.string.profile_area, stringResource(R.string.workspace_name)))
        Text(stringResource(R.string.disclaimer), style = MaterialTheme.typography.bodySmall)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.profile_notify),
                modifier = Modifier.weight(1f),
            )
            Switch(
                checked = watchEnabled,
                onCheckedChange = onWatchEnabled,
                enabled = !watchSaving,
            )
        }
        if (watchEnabled) {
            Text(stringResource(R.string.profile_notify_body))
            Text(stringResource(R.string.watch_radius, formatRadius(radiusMeters)))
            if (center != null) {
                Text(stringResource(R.string.watch_center), style = MaterialTheme.typography.bodySmall)
                WatchAreaMap(
                    center = center,
                    radiusMeters = radiusMeters,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),
                )
            }
            Slider(
                value = radiusMeters.toFloat(),
                onValueChange = { onRadius(it.toInt()) },
                valueRange = 200f..5_000f,
                steps = 47,
            )
            TextButton(onClick = onMoveCenter) {
                Text(stringResource(R.string.watch_move))
            }
            QuietHoursSection(
                enabled = quietHoursEnabled,
                quietHours = quietHours,
                onEnabled = onQuietHoursEnabled,
                onShiftStart = onShiftQuietStart,
                onShiftEnd = onShiftQuietEnd,
            )
        }
    }
}

@Composable
private fun QuietHoursSection(
    enabled: Boolean,
    quietHours: QuietHours,
    onEnabled: (Boolean) -> Unit,
    onShiftStart: (Int) -> Unit,
    onShiftEnd: (Int) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.quiet_hours),
            modifier = Modifier.weight(1f),
        )
        Switch(checked = enabled, onCheckedChange = onEnabled)
    }
    if (enabled) {
        Text(stringResource(R.string.quiet_hours_body), style = MaterialTheme.typography.bodySmall)
        HourStepper(
            label = stringResource(R.string.quiet_hours_from),
            hour = quietHours.startHour,
            onShift = onShiftStart,
        )
        HourStepper(
            label = stringResource(R.string.quiet_hours_to),
            hour = quietHours.endHour,
            onShift = onShiftEnd,
        )
        when {
            quietHours.isEmpty -> Text(
                text = stringResource(R.string.quiet_hours_empty),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
            )
            quietHours.covers(QuietHours.currentWarsawHour()) -> Text(
                text = stringResource(R.string.quiet_hours_now),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

@Composable
private fun HourStepper(label: String, hour: Int, onShift: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = label, modifier = Modifier.weight(1f))
        IconButton(onClick = { onShift(-1) }) {
            Icon(
                Icons.Filled.KeyboardArrowDown,
                contentDescription = stringResource(R.string.quiet_hours_earlier, label),
            )
        }
        Text(text = formatHour(hour), style = MaterialTheme.typography.titleMedium)
        IconButton(onClick = { onShift(1) }) {
            Icon(
                Icons.Filled.KeyboardArrowUp,
                contentDescription = stringResource(R.string.quiet_hours_later, label),
            )
        }
    }
}

private fun formatRadius(meters: Int): String {
    if (meters < 1000) {
        return "$meters m"
    }
    if (meters % 1000 == 0) {
        return "${meters / 1000} km"
    }
    return String.format(Locale.forLanguageTag("pl-PL"), "%.1f km", meters / 1000.0)
}

@Composable
private fun TypesSheet(
    boar: Boolean,
    onBoar: (Boolean) -> Unit,
    missingDog: Boolean,
    onMissingDog: (Boolean) -> Unit,
    unleashedDog: Boolean,
    onUnleashedDog: (Boolean) -> Unit,
    obstacle: Boolean,
    onObstacle: (Boolean) -> Unit,
    other: Boolean,
    onOther: (Boolean) -> Unit,
) {
    SheetColumn {
        Text(stringResource(R.string.my_types_title), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(R.string.my_types_body))
        TypeRow(stringResource(R.string.category_boar), boar, onBoar)
        TypeRow(stringResource(R.string.category_missing_dog), missingDog, onMissingDog)
        TypeRow(stringResource(R.string.category_dog_without_leash), unleashedDog, onUnleashedDog)
        TypeRow(stringResource(R.string.category_obstacle), obstacle, onObstacle)
        TypeRow(stringResource(R.string.category_other), other, onOther)
        ComingCategories()
    }
}

@Composable
private fun TypeRow(label: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onChecked(!checked) }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Text(label)
    }
}

@Composable
private fun SettingsSheet(onRefresh: () -> Unit) {
    SheetColumn {
        Text(stringResource(R.string.settings), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(R.string.settings_refresh_body))
        Button(onClick = onRefresh) {
            Text(stringResource(R.string.refresh))
        }
    }
}

@Composable
private fun SheetColumn(body: @Composable () -> Unit) {
    Column(
        modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        body()
    }
}

@Composable
private fun Disclaimer() {
    Text(
        text = stringResource(R.string.disclaimer),
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
        style = MaterialTheme.typography.bodySmall,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReportBar(
    selected: String,
    description: String,
    selectedDirection: String,
    canSend: Boolean,
    photoPreview: Bitmap?,
    preparingPhoto: Boolean,
    onSelect: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onSelectDirection: (String) -> Unit,
    onSend: () -> Unit,
    onTakePhoto: () -> Unit,
    onPickPhoto: () -> Unit,
    onRemovePhoto: () -> Unit,
) {
    Column(
        modifier = Modifier
            .padding(start = 24.dp, end = 24.dp, bottom = 32.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(stringResource(R.string.add_report), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(R.string.choose_type))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = selected == CATEGORY_WILD_BOAR,
                onClick = { onSelect(CATEGORY_WILD_BOAR) },
                label = { Text(stringResource(R.string.category_boar)) },
            )
            FilterChip(
                selected = selected == CATEGORY_MISSING_DOG,
                onClick = { onSelect(CATEGORY_MISSING_DOG) },
                label = { Text(stringResource(R.string.category_missing_dog)) },
            )
            FilterChip(
                selected = selected == CATEGORY_DOG_WITHOUT_LEASH,
                onClick = { onSelect(CATEGORY_DOG_WITHOUT_LEASH) },
                label = { Text(stringResource(R.string.category_dog_without_leash)) },
            )
            FilterChip(
                selected = selected == CATEGORY_OBSTACLE_ON_PATH,
                onClick = { onSelect(CATEGORY_OBSTACLE_ON_PATH) },
                label = { Text(stringResource(R.string.category_obstacle)) },
            )
            FilterChip(
                selected = selected == CATEGORY_OTHER_DANGERS,
                onClick = { onSelect(CATEGORY_OTHER_DANGERS) },
                label = { Text(stringResource(R.string.category_other)) },
            )
        }
        NoteField(
            selected = selected,
            description = description,
            onDescriptionChange = onDescriptionChange,
        )
        ComingCategories()
        if (selected != CATEGORY_OBSTACLE_ON_PATH) {
            Text(stringResource(R.string.direction_question), style = MaterialTheme.typography.titleMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DirectionChip(R.string.direction_n, "N", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_ne, "NE", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_e, "E", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_se, "SE", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_s, "S", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_sw, "SW", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_w, "W", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_nw, "NW", selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_standing, DIRECTION_STANDING, selectedDirection, onSelectDirection)
                DirectionChip(R.string.direction_unknown, DIRECTION_UNKNOWN, selectedDirection, onSelectDirection)
            }
        }
        PhotoSection(
            photoPreview = photoPreview,
            preparingPhoto = preparingPhoto,
            onTakePhoto = onTakePhoto,
            onPickPhoto = onPickPhoto,
            onRemovePhoto = onRemovePhoto,
        )
        Text(stringResource(R.string.report_place), style = MaterialTheme.typography.bodySmall)
        Button(onClick = onSend, enabled = canSend) {
            Text(stringResource(R.string.add))
        }
    }
}

@Composable
private fun DirectionChip(
    labelRes: Int,
    value: String,
    selected: String,
    onSelect: (String) -> Unit,
) {
    FilterChip(
        selected = selected == value,
        onClick = { onSelect(value) },
        label = { Text(stringResource(labelRes)) },
    )
}

@Composable
private fun PhotoSection(
    photoPreview: Bitmap?,
    preparingPhoto: Boolean,
    onTakePhoto: () -> Unit,
    onPickPhoto: () -> Unit,
    onRemovePhoto: () -> Unit,
) {
    Text(stringResource(R.string.photo_optional), style = MaterialTheme.typography.titleSmall)
    when {
        preparingPhoto -> Text(
            stringResource(R.string.photo_preparing),
            style = MaterialTheme.typography.bodySmall,
        )
        photoPreview != null -> {
            PhotoImage(
                photoBitmap = photoPreview,
                contentDescription = stringResource(R.string.photo_preview_description),
                maximumHeight = 220.dp,
            )
            Text(
                stringResource(R.string.photo_visibility_notice),
                style = MaterialTheme.typography.bodySmall,
            )
            TextButton(onClick = onRemovePhoto) {
                Text(stringResource(R.string.photo_remove))
            }
        }
        else -> Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = onTakePhoto) {
                Text(stringResource(R.string.photo_take))
            }
            OutlinedButton(onClick = onPickPhoto) {
                Text(stringResource(R.string.photo_pick))
            }
        }
    }
}

@Composable
private fun NoteField(
    selected: String,
    description: String,
    onDescriptionChange: (String) -> Unit,
) {
    val other = selected == CATEGORY_OTHER_DANGERS
    OutlinedTextField(
        value = description,
        onValueChange = onDescriptionChange,
        modifier = Modifier.fillMaxWidth(),
        label = {
            Text(stringResource(if (other) R.string.other_hazard_label else R.string.description_hint))
        },
        placeholder = if (other) {
            { Text(stringResource(R.string.other_hazard_hint)) }
        } else {
            null
        },
        supportingText = {
            Text(stringResource(R.string.note_count, description.length, MAX_NOTE_LENGTH))
        },
        singleLine = true,
        isError = if (other) description.trim().isEmpty() else description.length > MAX_NOTE_LENGTH,
    )
}

@Composable
private fun PhotoImage(photoBitmap: Bitmap, contentDescription: String, maximumHeight: Dp) {
    val imageBitmap = remember(photoBitmap) { photoBitmap.asImageBitmap() }
    Image(
        bitmap = imageBitmap,
        contentDescription = contentDescription,
        contentScale = ContentScale.Fit,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = maximumHeight),
    )
}

@Composable
private fun ComingCategories() {
    val email = stringResource(R.string.ideas_email)
    val text = buildAnnotatedString {
        append(stringResource(R.string.coming_categories))
        append(" ")
        withLink(
            LinkAnnotation.Url(
                "mailto:$email",
                TextLinkStyles(SpanStyle(color = MaterialTheme.colorScheme.primary)),
            ),
        ) {
            append(email)
        }
        append(".")
    }
    Text(text, style = MaterialTheme.typography.bodyMedium)
}

private const val GDANSK_LATITUDE = 54.37
private const val GDANSK_LONGITUDE = 18.65
private const val CITY_ZOOM = 10.5
private const val USER_ZOOM = 15.0
private const val ARROW_LENGTH_METERS = 80.0

// AC: UNKNOWN i STANDING_STILL nie mają strzałki.
private fun directionArrowsJson(sightings: List<Sighting>): String {
    val features = sightings.flatMap { sighting ->
        val bearing = when (sighting.direction) {
            "N" -> 0.0
            "NE" -> Math.PI / 4
            "E" -> Math.PI / 2
            "SE" -> 3 * Math.PI / 4
            "S" -> Math.PI
            "SW" -> 5 * Math.PI / 4
            "W" -> 3 * Math.PI / 2
            "NW" -> 7 * Math.PI / 4
            else -> return@flatMap emptyList()
        }

        val startLon = sighting.longitude
        val startLat = sighting.latitude

        fun offset(
            lon: Double,
            lat: Double,
            angle: Double,
            distance: Double
        ): Pair<Double, Double> {
            val latRad = Math.toRadians(lat)
            val dLat = distance * Math.cos(angle) / 111_320.0
            val dLon = distance * Math.sin(angle) /
                    (111_320.0 * Math.cos(latRad))

            return Pair(lon + dLon, lat + dLat)
        }

        // Koniec strzałki
        val (tipLon, tipLat) = offset(
            startLon, startLat, bearing, ARROW_LENGTH_METERS
        )

        // Podstawa grotu
        val headLength = ARROW_LENGTH_METERS * 0.15
        val headWidth = ARROW_LENGTH_METERS * 0.06

        val (baseLon, baseLat) = offset(
            startLon,
            startLat,
            bearing,
            ARROW_LENGTH_METERS - headLength
        )

        // Ramiona grotu
        val (leftLon, leftLat) = offset(
            baseLon, baseLat, bearing - Math.PI / 2, headWidth
        )

        val (rightLon, rightLat) = offset(
            baseLon, baseLat, bearing + Math.PI / 2, headWidth
        )

        val from = "[${fmt(startLon)},${fmt(startLat)}]"
        val tip = "[${fmt(tipLon)},${fmt(tipLat)}]"
        val left = "[${fmt(leftLon)},${fmt(leftLat)}]"
        val right = "[${fmt(rightLon)},${fmt(rightLat)}]"

        listOf(
            // Główna linia
            """{"type":"Feature","geometry":{"type":"LineString","coordinates":[$from,$tip]},"properties":{}}""",

            // Grot strzałki
            """{"type":"Feature","geometry":{"type":"LineString","coordinates":[$left,$tip,$right]},"properties":{}}"""
        )
    }

    return """{"type":"FeatureCollection","features":[${features.joinToString(",")}]}"""
}

private fun fmt(value: Double): String = String.format(Locale.US, "%.6f", value)

@Composable
private fun DetailsCard(sighting: Sighting, photoState: SightingPhotoState?, onClose: () -> Unit) {
    Card(modifier = Modifier.padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(categoryLabel(sighting.category), style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = onClose) {
                    Icon(Icons.Filled.Close, contentDescription = stringResource(R.string.close))
                }
            }
            Text(stringResource(R.string.time_label) + ": " + formatSubmitted(sighting.submittedAt))
            Text(
                stringResource(R.string.place_label) + ": " +
                        "%.5f, %.5f".format(sighting.latitude, sighting.longitude),
            )
            Text(stringResource(R.string.direction_label) + ": " + directionLabel(sighting.direction))
            if (sighting.description.isNotBlank()) {
                Text(
                    stringResource(R.string.note_label) + ": " + sighting.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                )
            }
            when (val matchingPhotoState = photoState?.takeIf { candidate -> candidate.sightingId == sighting.id }) {
                is SightingPhotoState.Loaded -> PhotoImage(
                    photoBitmap = matchingPhotoState.photoBitmap,
                    contentDescription = stringResource(R.string.photo_details_description),
                    maximumHeight = 180.dp,
                )
                is SightingPhotoState.Failed -> Text(
                    stringResource(R.string.photo_load_failed),
                    style = MaterialTheme.typography.bodySmall,
                )
                null -> Unit
            }
            Text(stringResource(R.string.details_disclaimer), style = MaterialTheme.typography.bodySmall)
        }
    }
}