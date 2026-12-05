package pl.safespot.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuietHoursTest {
    @Test fun rangeInsideOneDayIncludesStartAndExcludesEnd() {
        val quietHours = QuietHours(startHour = 13, endHour = 15)
        assertFalse(quietHours.covers(12))
        assertTrue(quietHours.covers(13))
        assertTrue(quietHours.covers(14))
        assertFalse(quietHours.covers(15))
    }

    @Test fun rangeCanCrossMidnight() {
        val quietHours = QuietHours(startHour = 22, endHour = 6)
        listOf(22, 23, 0, 5).forEach { hour -> assertTrue(quietHours.covers(hour)) }
        listOf(6, 12, 21).forEach { hour -> assertFalse(quietHours.covers(hour)) }
    }

    @Test fun sameStartAndEndIsEmptyAndNeverSilencesTheDay() {
        val quietHours = QuietHours(startHour = 8, endHour = 8)
        assertTrue(quietHours.isEmpty)
        (0 until 24).forEach { hour -> assertFalse(quietHours.covers(hour)) }
    }

    @Test fun shiftingWrapsAroundMidnight() {
        assertEquals(0, QuietHours.shiftHour(23, 1))
        assertEquals(23, QuietHours.shiftHour(0, -1))
        assertEquals(7, QuietHours.normalizeHour(31))
    }

    @Test fun hourIsShownWithTwoDigits() {
        assertEquals("06:00", formatHour(6))
        assertEquals("22:00", formatHour(22))
    }
}
