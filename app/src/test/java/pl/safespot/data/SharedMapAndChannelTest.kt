package pl.safespot.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class SharedMapAndChannelTest {
    @Test fun mapStyleAndSightingChannelEachLiveInOnePlace() {
        val root = listOf(File("app/src/main"), File("src/main")).first { it.isDirectory }
        val sources = root.walkTopDown().filter { it.isFile && it.extension == "kt" }.toList()
        val styleUrl = "https://tiles.openfreemap.org/styles/liberty"
        val styleHits = sources.filter { it.readText().contains(styleUrl) }
        assertEquals(listOf("MapStyle.kt"), styleHits.map { it.name })
        val channelHits = sources.filter { it.readText().contains("createNotificationChannel") }
        assertEquals(listOf("SightingChannel.kt"), channelHits.map { it.name })
        val app = sources.first { it.name == "SafeSpotApp.kt" }.readText()
        val service = sources.first { it.name == "SpotMessagingService.kt" }.readText()
        assertTrue(app.contains("ensureSightingChannel()"))
        assertTrue(service.contains("ensureSightingChannel()"))
        assertTrue(service.contains("SIGHTING_CHANNEL_ID"))
    }
}
