package pl.safespot.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class FooterCopyTest {
    private fun text(vararg paths: String) = paths.map { path -> File(path) }.first { file -> file.isFile }.readText()

    @Test fun footerHasSevenDailyLinesAndAGrantSentence() {
        val strings = text("app/src/main/res/values/strings.xml", "src/main/res/values/strings.xml")
        val dailyLines = strings
            .substringAfter("<string-array name=\"footer_daily_lines\">")
            .substringBefore("</string-array>")
        assertEquals(7, Regex("<item>").findAll(dailyLines).count())
        assertTrue(strings.contains("Dofinansowano ze środków: %1\$s"))
        assertFalse(strings.contains("oficjaln", ignoreCase = true))
    }

    @Test fun workspaceSeedStartsWithoutAGrant() {
        val seed = text("firebase/seed/workspace.json", "../firebase/seed/workspace.json")
        assertTrue(seed.contains("\"grantName\": \"\""))
    }
}
