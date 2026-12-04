package pl.safespot.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.CameraUpdate
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.layers.CircleLayer
import org.maplibre.compose.layers.FillLayer
import org.maplibre.compose.layers.LineLayer
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.rememberMapState
import org.maplibre.compose.overlay.MapOverlay
import org.maplibre.compose.overlay.include
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.Position
import pl.safespot.data.GeoPoint
import kotlin.math.cos
import kotlin.math.ln

@Composable
fun WatchAreaMap(
    center: GeoPoint,
    radiusMeters: Int,
    modifier: Modifier = Modifier,
) {
    val areaJson = remember(center, radiusMeters) {
        unionAreaGeoJson(
            listOf(AreaPoint(center.latitude, center.longitude)),
            radiusMeters.toDouble(),
        )
    }
    val pointJson = remember(center) {
        pointsGeoJson(listOf("center" to AreaPoint(center.latitude, center.longitude)))
    }
    val zoom = remember(center.latitude, radiusMeters) {
        watchZoom(center.latitude, radiusMeters)
    }
    val mapState = rememberMapState(
        baseStyle = BaseStyle.Uri(OPENFREEMAP_LIBERTY),
        initialCameraPosition = CameraPosition(
            center = Position(latitude = center.latitude, longitude = center.longitude),
            zoom = zoom,
        ),
    ) {
        val area = rememberGeoJsonSource(GeoJsonData.JsonString(areaJson))
        FillLayer(
            id = "watch-area",
            source = area,
            color = const(Color(0xFF1565C0)),
            opacity = const(0.22f),
        )
        LineLayer(
            id = "watch-area-line",
            source = area,
            color = const(Color(0xFF1565C0)),
            width = const(2.dp),
        )
        val point = rememberGeoJsonSource(GeoJsonData.JsonString(pointJson))
        CircleLayer(
            id = "watch-center",
            source = point,
            color = const(Color(0xFF1565C0)),
            radius = const(6.dp),
            strokeColor = const(Color.White),
            strokeWidth = const(2.dp),
        )
    }
    LaunchedEffect(center.latitude, center.longitude, zoom) {
        mapState.animateCamera(
            update = CameraUpdate(
                center = Position(latitude = center.latitude, longitude = center.longitude),
                zoom = zoom,
            ),
        )
    }
    MaplibreMap(modifier = modifier, state = mapState) {
        include(MapOverlay.Default)
        OpenStreetMapCredit(
            Modifier.align(Alignment.BottomCenter).padding(8.dp),
        )
    }
}

private fun watchZoom(latitude: Double, radiusMeters: Int): Double {
    val metersPerPixelAtZoom0 = 156543.03392 * cos(Math.toRadians(latitude))
    val targetPixels = 280.0
    val zoom = ln(metersPerPixelAtZoom0 * targetPixels / (radiusMeters * 2.4)) / ln(2.0)
    return zoom.coerceIn(10.0, 17.0)
}
