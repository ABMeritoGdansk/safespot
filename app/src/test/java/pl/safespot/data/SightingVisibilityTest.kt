package pl.safespot.data

import com.google.firebase.Timestamp
import org.junit.Assert.assertEquals
import org.junit.Test

class SightingVisibilityTest {
    private fun report(id: String, expiresSeconds: Long) = Sighting(
        id = id, category = CATEGORY_WILD_BOAR,
        latitude = 54.35, longitude = 18.65,
        submittedAt = Timestamp(1, 0), expiresAt = Timestamp(expiresSeconds, 0),
        description = "",
    )

    @Test fun reportDisappearsWithoutAnotherServerSnapshot() {
        val originalSnapshot = listOf(report("a", 10))
        assertEquals(listOf("a"), activeSightings(originalSnapshot, 9_999).map { it.id })
        assertEquals(emptyList<Sighting>(), activeSightings(originalSnapshot, 10_000))
        assertEquals(emptyList<Sighting>(), activeSightings(originalSnapshot, 10_001))
    }

    @Test fun onlyFutureReportsSurviveInMixedSnapshot() {
        val reports = listOf(report("expired", 5), report("now", 10), report("future", 11))
        assertEquals(listOf("future"), activeSightings(reports, 10_000).map { it.id })
    }
}
