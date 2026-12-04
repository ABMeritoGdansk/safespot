package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class UnusedCopyTest {
    private fun text(vararg paths: String) = paths.map { File(it) }.first { it.isFile }.readText()

    @Test fun unusedDescriptionCopyIsGoneAndTheReportStillSendsAnEmptyDescription() {
        val strings = text(
            "app/src/main/res/values/strings.xml",
            "src/main/res/values/strings.xml",
        )
        val models = text(
            "app/src/main/java/pl/safespot/data/Models.kt",
            "src/main/java/pl/safespot/data/Models.kt",
        )
        val submit = text(
            "app/src/main/java/pl/safespot/data/SightingRepository.kt",
            "src/main/java/pl/safespot/data/SightingRepository.kt",
        )
        listOf("pick_place", "description_hint", "description_too_long").forEach { name ->
            assertFalse(strings.contains("name=\"$name\""))
        }
        assertFalse(strings.contains("name=\"send\""))
        assertFalse(strings.contains("name=\"cancel\""))
        assertFalse(models.contains("MAX_DESCRIPTION_LENGTH"))
        assertTrue(submit.contains("\"description\" to cleanDescription"))
        assertTrue(submit.contains("category != CATEGORY_OTHER_DANGERS && cleanDescription.isNotEmpty()"))
    }
}
