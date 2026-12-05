package pl.safespot.data

import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

const val WORKSPACE_ID = "dziki-w-gdansku"
const val AREA_RADIUS_METERS = 50.0
const val SIGHTING_LIFETIME_MINUTES = 120L
const val SIGHTINGS_PER_HOUR = 5
const val WINDOW_MILLIS = 60L * 60L * 1000L

data class Sighting(
    val id: String,
    val category: String,
    val latitude: Double,
    val longitude: Double,
    val submittedAt: Timestamp,
    val expiresAt: Timestamp,
    val description: String,
    val direction: String = DIRECTION_UNKNOWN,
)

fun categoryLabel(category: String): String = when (category) {
    CATEGORY_WILD_BOAR -> "Dzik"
    CATEGORY_MISSING_DOG -> "Zgubiony pies"
    CATEGORY_DOG_WITHOUT_LEASH -> "Pies bez smyczy"
    CATEGORY_OBSTACLE_ON_PATH -> "Przeszkoda na ścieżce"
    CATEGORY_OTHER_DANGERS -> "Inne zagrożenie"
    else -> category
}

fun directionLabel(direction: String): String = when (direction) {
    "N" -> "Północ"
    "NE" -> "Północny wschód"
    "E" -> "Wschód"
    "SE" -> "Południowy wschód"
    "S" -> "Południe"
    "SW" -> "Południowy zachód"
    "W" -> "Zachód"
    "NW" -> "Północny zachód"
    DIRECTION_STANDING -> "Stoi w miejscu"
    else -> "Nie wiem"
}

fun formatSubmitted(timestamp: Timestamp): String {
    val format = SimpleDateFormat("d MMMM yyyy, HH:mm", Locale.forLanguageTag("pl-PL"))
    format.timeZone = TimeZone.getTimeZone("Europe/Warsaw")
    return format.format(timestamp.toDate())
}