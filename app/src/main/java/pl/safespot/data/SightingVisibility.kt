package pl.safespot.data

/** At the exact expiry instant a community report is no longer active. */
fun activeSightings(sightings: List<Sighting>, nowMillis: Long): List<Sighting> =
    sightings.filter { it.expiresAt.toDate().time > nowMillis }
