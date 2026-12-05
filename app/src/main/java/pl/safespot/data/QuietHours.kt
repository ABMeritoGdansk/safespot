package pl.safespot.data

import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

data class QuietHours(
    val startHour: Int,
    val endHour: Int,
) {
    val isEmpty: Boolean
        get() = startHour == endHour

    fun covers(hour: Int): Boolean {
        if (isEmpty) {
            return false
        }
        if (startHour < endHour) {
            return hour in startHour until endHour
        }
        return hour >= startHour || hour < endHour
    }

    companion object {
        private const val HOURS_PER_DAY = 24
        private const val WARSAW_TIME_ZONE = "Europe/Warsaw"

        val DEFAULT = QuietHours(startHour = 22, endHour = 6)

        fun shiftHour(hour: Int, step: Int): Int = Math.floorMod(hour + step, HOURS_PER_DAY)

        fun normalizeHour(hour: Int): Int = Math.floorMod(hour, HOURS_PER_DAY)

        fun currentWarsawHour(): Int =
            Calendar.getInstance(TimeZone.getTimeZone(WARSAW_TIME_ZONE)).get(Calendar.HOUR_OF_DAY)
    }
}

fun formatHour(hour: Int): String = String.format(Locale.ROOT, "%02d:00", hour)
