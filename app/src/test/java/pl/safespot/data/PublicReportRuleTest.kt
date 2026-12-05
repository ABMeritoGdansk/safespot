package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class PublicReportRuleTest {
    @Test fun fiveCategoriesDirectionAndOnePhotoStayInTheRules() {
        val rules = listOf(File("firebase/firestore.rules"), File("../firebase/firestore.rules"))
            .first { it.isFile }
            .readText()
        val sighting = rules.substringAfter("function validSighting").substringBefore("match /sightings/")
        listOf("WILD_BOAR", "MISSING_DOG", "DOG_WITHOUT_LEASH", "OBSTACLE_ON_PATH", "OTHER_DANGERS")
            .forEach { category -> assertTrue(sighting.contains("'$category'")) }
        assertTrue(sighting.contains("data.category == 'OBSTACLE_ON_PATH' && data.direction == 'UNKNOWN'"))
        assertTrue(sighting.contains("data.description.size() <= 80"))
        assertTrue(sighting.contains("data.category == 'OTHER_DANGERS' && data.description.size() >= 1"))
        assertTrue(sighting.contains("data.category != 'OTHER_DANGERS'"))
        assertFalse(sighting.contains("data.category != 'OTHER_DANGERS' && data.description.size() == 0"))
        val photos = rules.substringAfter("match /sightingPhotos/")
        assertTrue(photos.contains("allow list, update, delete: if false"))
        assertTrue(rules.substringAfter("function validPhoto").contains("data.image.size() <= 1000000"))
    }
}
