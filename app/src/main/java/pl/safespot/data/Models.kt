package pl.safespot.data

import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

const val WORKSPACE_ID = "dziki-w-gdansku"
const val CATEGORY_WILD_BOAR = "WILD_BOAR"
const val CATEGORY_MISSING_DOG = "MISSING_DOG"
const val CATEGORY_DOG_WITHOUT_LEASH = "DOG_WITHOUT_LEASH"
const val CATEGORY_OBSTACLE_ON_PATH = "OBSTACLE_ON_PATH"
const val CATEGORY_OTHER_DANGERS = "OTHER_DANGERS"
const val AREA_RADIUS_METERS = 50.0
const val MAX_DESCRIPTION_LENGTH = 80
const val SIGHTING_LIFETIME_MINUTES = 120L
const val MAX_CATEGORY_LENGTH = 80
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
)

fun categoryLabel(category: String): String = when (category) {
    CATEGORY_WILD_BOAR -> "Dzik"
    CATEGORY_MISSING_DOG -> "Zagubiony pies"
    CATEGORY_DOG_WITHOUT_LEASH -> "Pies bez smyczy"
    CATEGORY_OBSTACLE_ON_PATH -> "Przeszkoda na ścieżce"
    CATEGORY_OTHER_DANGERS -> "Inne zagrożenie"
    else -> category
}

fun formatSubmitted(timestamp: Timestamp): String {
    val format = SimpleDateFormat("d MMMM yyyy, HH:mm", Locale.forLanguageTag("pl-PL"))
    format.timeZone = TimeZone.getTimeZone("Europe/Warsaw")
    return format.format(timestamp.toDate())
}
