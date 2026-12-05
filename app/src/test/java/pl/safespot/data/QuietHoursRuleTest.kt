package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class QuietHoursRuleTest {
    private fun text(vararg paths: String) = paths.map { path -> File(path) }.first { file -> file.isFile }.readText()

    @Test fun watchRulesAcceptOnlyAValidQuietRange() {
        val rules = text("firebase/firestore.rules", "../firebase/firestore.rules")
        val quietHours = rules.substringAfter("function validQuietHours").substringBefore("function validWatch")
        val watch = rules.substringAfter("function validWatch").substringBefore("match /watchProofs/")
        assertTrue(quietHours.contains("!('quietStartHour' in data) && !('quietEndHour' in data)"))
        assertTrue(quietHours.contains("data.quietStartHour != data.quietEndHour"))
        assertTrue(watch.contains("'quietStartHour', 'quietEndHour'"))
        assertTrue(watch.contains("validQuietHours(data)"))
    }

    @Test fun functionSkipsQuietPhonesAndCoversEveryPublicCategory() {
        val function = text("firebase/functions/index.js", "../firebase/functions/index.js")
        assertFalse(function.contains("sighting.category !== \"WILD_BOAR\""))
        assertTrue(function.contains("notificationFor(sighting.category)"))
        assertTrue(function.contains("isQuietNow(watch, now)"))
    }
}
