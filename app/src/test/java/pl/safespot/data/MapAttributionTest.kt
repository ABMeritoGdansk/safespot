package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class MapAttributionTest {
    @Test fun bothMapsShowTheOpenStreetMapCreditAndTheRepoHasNoCodeLicense() {
        val root = listOf(File("app/src/main"), File("src/main")).first { it.isDirectory }
        val map = root.resolve("java/pl/safespot/ui/MapScreen.kt").readText()
        val watch = root.resolve("java/pl/safespot/ui/WatchAreaMap.kt").readText()
        val strings = root.resolve("res/values/strings.xml").readText()
        assertTrue(map.contains("OpenStreetMapCredit("))
        assertTrue(watch.contains("OpenStreetMapCredit("))
        assertTrue(strings.contains("name=\"osm_credit\">© OpenStreetMap<"))
        assertTrue(strings.contains("https://www.openstreetmap.org/copyright"))
        assertFalse(File("LICENSE").isFile)
    }
}
