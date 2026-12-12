package pl.safespot.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DailyFooterTest {
    @Test fun epochStartIsDayZero() {
        assertEquals(0L, DailyFooter.warsawEpochDay(0L))
    }

    @Test fun dayChangesAtWarsawMidnightInWinter() {
        assertEquals(20468L, DailyFooter.warsawEpochDay(1768516200000L))
        assertEquals(20469L, DailyFooter.warsawEpochDay(1768519800000L))
    }

    @Test fun dayChangesAtWarsawMidnightInSummer() {
        assertEquals(20649L, DailyFooter.warsawEpochDay(1784151000000L))
        assertEquals(20650L, DailyFooter.warsawEpochDay(1784154600000L))
    }

    @Test fun linesFollowTheCalendarAndWrapAfterAWeek() {
        val sevenDays = (20468L until 20475L).map { epochDay -> DailyFooter.lineIndex(epochDay, 7) }
        assertEquals(7, sevenDays.toSet().size)
        assertEquals(DailyFooter.lineIndex(20468L, 7), DailyFooter.lineIndex(20475L, 7))
        assertEquals(6, DailyFooter.lineIndex(-1L, 7))
    }

    @Test fun blankGrantNameKeepsTheDailyLine() {
        assertNull(DailyFooter.cleanGrantName(null))
        assertNull(DailyFooter.cleanGrantName("   "))
        assertEquals("Fundusz Gdański", DailyFooter.cleanGrantName("  Fundusz Gdański "))
    }
}
