package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class WatchDeleteRuleTest {
    private fun text(vararg paths: String) = paths.map { File(it) }.first { it.isFile }.readText()

    @Test fun turningOffNotificationsDeletesTheWatchDocument() {
        val watches = text("firebase/firestore.rules", "../firebase/firestore.rules")
            .substringAfter("match /watches/{installId}")
        assertTrue(watches.contains("allow delete: if installId.matches('^[0-9a-f]{32}$')"))
        assertFalse(watches.contains("allow read, delete: if false"))

        val strings = text(
            "app/src/main/res/values/strings.xml",
            "src/main/res/values/strings.xml",
        )
        assertTrue(strings.contains("Wyłączenie powiadomień usuwa ten zapis."))
        assertFalse(strings.contains("RODO"))

        val start = text(
            "app/src/main/java/pl/safespot/ui/StartScreen.kt",
            "src/main/java/pl/safespot/ui/StartScreen.kt",
        )
        val profile = text(
            "app/src/main/java/pl/safespot/ui/MapScreen.kt",
            "src/main/java/pl/safespot/ui/MapScreen.kt",
        )
        val model = text(
            "app/src/main/java/pl/safespot/ui/MapViewModel.kt",
            "src/main/java/pl/safespot/ui/MapViewModel.kt",
        )
        assertTrue(start.contains("R.string.data_notice"))
        assertTrue(profile.contains("R.string.data_notice"))
        assertTrue(model.contains("watchRepository.delete()"))
    }
}
