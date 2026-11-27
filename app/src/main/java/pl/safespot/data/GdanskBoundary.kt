package pl.safespot.data

import android.content.Context
import org.json.JSONObject

class GdanskBoundary private constructor(
    val points: List<GeoPoint>,
) {
    fun contains(latitude: Double, longitude: Double): Boolean {
        var inside = false
        var j = points.lastIndex
        for (i in points.indices) {
            val yi = points[i].latitude
            val xi = points[i].longitude
            val yj = points[j].latitude
            val xj = points[j].longitude
            val crosses = (yi > latitude) != (yj > latitude)
            if (crosses) {
                val xCross = (xj - xi) * (latitude - yi) / (yj - yi) + xi
                if (longitude < xCross) {
                    inside = !inside
                }
            }
            j = i
        }
        return inside
    }

    companion object {
        fun load(context: Context): GdanskBoundary {
            val text = context.assets.open("gdansk-boundary.json").bufferedReader().use { it.readText() }
            val outer = JSONObject(text).getJSONArray("outer")
            val points = buildList {
                for (index in 0 until outer.length()) {
                    val pair = outer.getJSONArray(index)
                    add(GeoPoint(pair.getDouble(0), pair.getDouble(1)))
                }
            }
            return GdanskBoundary(points)
        }
    }
}
