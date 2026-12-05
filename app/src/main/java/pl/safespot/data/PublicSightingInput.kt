package pl.safespot.data

const val CATEGORY_WILD_BOAR = "WILD_BOAR"
const val CATEGORY_MISSING_DOG = "MISSING_DOG"
const val CATEGORY_DOG_WITHOUT_LEASH = "DOG_WITHOUT_LEASH"
const val CATEGORY_OBSTACLE_ON_PATH = "OBSTACLE_ON_PATH"
const val CATEGORY_OTHER_DANGERS = "OTHER_DANGERS"
const val MAX_NOTE_LENGTH = 80
const val MAX_OTHER_HAZARD_LENGTH = MAX_NOTE_LENGTH
const val DIRECTION_UNKNOWN = "UNKNOWN"
const val DIRECTION_STANDING = "STANDING_STILL"
val SIGHTING_DIRECTIONS = listOf("N", "NE", "E", "SE", "S", "SW", "W", "NW")

internal val publicSightingCategories = setOf(
    CATEGORY_WILD_BOAR,
    CATEGORY_MISSING_DOG,
    CATEGORY_DOG_WITHOUT_LEASH,
    CATEGORY_OBSTACLE_ON_PATH,
    CATEGORY_OTHER_DANGERS,
)

class RejectedWriteException : Exception()

internal data class PublicSightingInput(
    val description: String,
    val direction: String,
)

internal fun validatePublicSightingInput(
    category: String,
    description: String,
    direction: String,
): PublicSightingInput {
    if (category !in publicSightingCategories) {
        throw RejectedWriteException()
    }

    val cleanDescription = description.trim()
    if (cleanDescription.contains('\n') || cleanDescription.contains('\r')) {
        throw RejectedWriteException()
    }
    if (cleanDescription.length > MAX_NOTE_LENGTH) {
        throw RejectedWriteException()
    }
    if (category == CATEGORY_OTHER_DANGERS && cleanDescription.isEmpty()) {
        throw RejectedWriteException()
    }

    val storedDirection = if (category == CATEGORY_OBSTACLE_ON_PATH) DIRECTION_UNKNOWN else direction
    if (storedDirection != DIRECTION_UNKNOWN &&
        storedDirection != DIRECTION_STANDING &&
        storedDirection !in SIGHTING_DIRECTIONS
    ) {
        throw RejectedWriteException()
    }
    return PublicSightingInput(cleanDescription, storedDirection)
}

internal fun sightingBearingRadians(direction: String): Double? =
    SIGHTING_DIRECTIONS.indexOf(direction).takeIf { it >= 0 }?.let { it * Math.PI / 4 }
