package pl.safespot.ui

import org.locationtech.jts.geom.Coordinate
import org.locationtech.jts.geom.Geometry
import org.locationtech.jts.geom.GeometryFactory
import org.locationtech.jts.geom.MultiPolygon
import org.locationtech.jts.geom.Polygon
import org.locationtech.jts.operation.union.UnaryUnionOp
import pl.safespot.data.AREA_RADIUS_METERS
import pl.safespot.data.GeoPoint
import kotlin.math.PI
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

data class AreaPoint(val latitude: Double, val longitude: Double)

private val geometryFactory = GeometryFactory()
private const val EMPTY_COLLECTION = """{"type":"FeatureCollection","features":[]}"""

fun boundaryGeoJson(points: List<GeoPoint>): String {
    if (points.isEmpty()) {
        return EMPTY_COLLECTION
    }
    val coordinates = buildList {
        points.forEach { add(coordinate(it.longitude, it.latitude)) }
        val first = points.first()
        val last = points.last()
        if (first.latitude != last.latitude || first.longitude != last.longitude) {
            add(coordinate(first.longitude, first.latitude))
        }
    }
    val ring = coordinates.joinToString(prefix = "[", postfix = "]")
    return featureCollection("""{"type":"Polygon","coordinates":[$ring]}""")
}

fun unionAreaGeoJson(
    points: List<AreaPoint>,
    radiusMeters: Double = AREA_RADIUS_METERS,
): String {
    if (points.isEmpty()) {
        return EMPTY_COLLECTION
    }
    val circles = points.map { circle(it, radiusMeters) }
    val merged = if (circles.size == 1) circles.first() else UnaryUnionOp.union(circles)
    return featureCollection(geometryJson(merged))
}

fun pointsGeoJson(points: List<Pair<String, AreaPoint>>): String {
    if (points.isEmpty()) {
        return EMPTY_COLLECTION
    }
    val features = points.joinToString(",") { (id, point) ->
        val safeId = id.replace("\\", "\\\\").replace("\"", "\\\"")
        """{"type":"Feature","properties":{"id":"$safeId"},"geometry":{"type":"Point","coordinates":[${point.longitude},${point.latitude}]}}"""
    }
    return """{"type":"FeatureCollection","features":[$features]}"""
}

private fun circle(point: AreaPoint, radiusMeters: Double, steps: Int = 64): Polygon {
    val earth = 6_371_000.0
    val angular = radiusMeters / earth
    val lat1 = Math.toRadians(point.latitude)
    val lon1 = Math.toRadians(point.longitude)
    val coordinates = Array(steps + 1) { index ->
        val bearing = 2.0 * PI * (index % steps) / steps
        val lat2 = asin(sin(lat1) * cos(angular) + cos(lat1) * sin(angular) * cos(bearing))
        val lon2 = lon1 + atan2(
            sin(bearing) * sin(angular) * cos(lat1),
            cos(angular) - sin(lat1) * sin(lat2),
        )
        Coordinate(Math.toDegrees(lon2), Math.toDegrees(lat2))
    }
    coordinates[steps] = Coordinate(coordinates[0].x, coordinates[0].y)
    return geometryFactory.createPolygon(coordinates)
}

private fun geometryJson(geometry: Geometry): String = when (geometry) {
    is Polygon -> polygonJson(geometry)
    is MultiPolygon -> {
        val parts = (0 until geometry.numGeometries).joinToString(",") {
            polygonCoordinates(geometry.getGeometryN(it) as Polygon)
        }
        """{"type":"MultiPolygon","coordinates":[$parts]}"""
    }
    else -> """{"type":"GeometryCollection","geometries":[]}"""
}

private fun polygonJson(polygon: Polygon): String =
    """{"type":"Polygon","coordinates":${polygonCoordinates(polygon)}}"""

private fun polygonCoordinates(polygon: Polygon): String {
    val rings = buildList {
        add(ringJson(polygon.exteriorRing.coordinates))
        for (index in 0 until polygon.numInteriorRing) {
            add(ringJson(polygon.getInteriorRingN(index).coordinates))
        }
    }
    return rings.joinToString(prefix = "[", postfix = "]")
}

private fun ringJson(coordinates: Array<Coordinate>): String =
    coordinates.joinToString(prefix = "[", postfix = "]") { coordinate(it.x, it.y) }

private fun coordinate(longitude: Double, latitude: Double): String = "[$longitude,$latitude]"

private fun featureCollection(geometry: String): String =
    """{"type":"FeatureCollection","features":[{"type":"Feature","properties":{},"geometry":$geometry}]}"""
