package pl.safespot.data

import java.util.Calendar
import java.util.TimeZone

object DailyFooter {
    private const val MILLIS_PER_DAY = 86_400_000L
    private const val WARSAW_TIME_ZONE = "Europe/Warsaw"
    private const val UTC_TIME_ZONE = "UTC"

    fun warsawEpochDay(nowMillis: Long): Long {
        val warsawCalendar = Calendar.getInstance(TimeZone.getTimeZone(WARSAW_TIME_ZONE))
        warsawCalendar.timeInMillis = nowMillis
        val utcCalendar = Calendar.getInstance(TimeZone.getTimeZone(UTC_TIME_ZONE))
        utcCalendar.clear()
        utcCalendar.set(
            warsawCalendar.get(Calendar.YEAR),
            warsawCalendar.get(Calendar.MONTH),
            warsawCalendar.get(Calendar.DAY_OF_MONTH),
        )
        return Math.floorDiv(utcCalendar.timeInMillis, MILLIS_PER_DAY)
    }

    fun lineIndex(epochDay: Long, lineCount: Int): Int =
        Math.floorMod(epochDay, lineCount.toLong()).toInt()

    fun cleanGrantName(grantName: String?): String? =
        grantName?.trim()?.takeIf { trimmedName -> trimmedName.isNotEmpty() }
}
