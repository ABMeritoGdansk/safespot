package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class UnusedCopyTest {
    private fun text(vararg paths: String) = paths.map { File(it) }.first { it.isFile }.readText()

    @Test fun noteCopyIsUsedAndTheReportSendsTheDescription() {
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
        val validation = text(
            "app/src/main/java/pl/safespot/data/PublicSightingInput.kt",
            "src/main/java/pl/safespot/data/PublicSightingInput.kt",
        )
        listOf("pick_place", "description_too_long").forEach { name ->
            assertFalse(strings.contains("name=\"$name\""))
        }
        assertFalse(strings.contains("name=\"send\""))
        assertFalse(strings.contains("name=\"cancel\""))
        assertFalse(models.contains("MAX_DESCRIPTION_LENGTH"))
        assertTrue(strings.contains("name=\"description_hint\""))
        assertTrue(strings.contains("name=\"note_too_long\""))
        assertTrue(submit.contains("\"description\" to input.description"))
        assertTrue(validation.contains("cleanDescription.length > MAX_NOTE_LENGTH"))
        assertTrue(validation.contains(
            "category == CATEGORY_OTHER_DANGERS && cleanDescription.isEmpty()"
        ))
    }
}
