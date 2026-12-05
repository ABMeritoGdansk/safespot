package pl.safespot.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class PublicSightingAcceptanceTest {
    @Test fun us05AcceptsFiveCategoriesAndTrimsTheRequiredSingleLine() {
        val categoriesWithOptionalNote = listOf(
            CATEGORY_WILD_BOAR,
            CATEGORY_MISSING_DOG,
            CATEGORY_DOG_WITHOUT_LEASH,
            CATEGORY_OBSTACLE_ON_PATH,
        )
        categoriesWithOptionalNote.forEach { category ->
            assertEquals("", validatePublicSightingInput(category, "", DIRECTION_UNKNOWN).description)
            assertEquals(
                "krótka notatka",
                validatePublicSightingInput(category, " krótka notatka ", DIRECTION_UNKNOWN).description,
            )
        }
        val longestAllowed = "a".repeat(80)
        assertEquals(
            longestAllowed,
            validatePublicSightingInput(CATEGORY_OTHER_DANGERS, " $longestAllowed ", DIRECTION_UNKNOWN).description,
        )
    }

    @Test fun us05RejectsEmptyOverlongOrMultilineDescriptionAndUnknownCategory() {
        listOf("", "   ", "a".repeat(81), "a".repeat(10_000), "linia\nlinia", "linia\rlinia").forEach { invalidText ->
            assertThrows(RejectedWriteException::class.java) {
                validatePublicSightingInput(CATEGORY_OTHER_DANGERS, invalidText, DIRECTION_UNKNOWN)
            }
        }
        listOf("a".repeat(81), "linia\nlinia", "linia\rlinia").forEach { invalidText ->
            assertThrows(RejectedWriteException::class.java) {
                validatePublicSightingInput(CATEGORY_WILD_BOAR, invalidText, DIRECTION_UNKNOWN)
            }
        }
        assertThrows(RejectedWriteException::class.java) {
            validatePublicSightingInput("UNKNOWN_CATEGORY", "", DIRECTION_UNKNOWN)
        }
    }

    @Test fun us07OnlyNonemptyPhotosUpToOneMillionBytesFit() {
        assertFalse(PhotoSizing.fitsByteLimit(0))
        assertTrue(PhotoSizing.fitsByteLimit(1))
        assertTrue(PhotoSizing.fitsByteLimit(1_000_000))
        assertFalse(PhotoSizing.fitsByteLimit(1_000_001))
        assertFalse(PhotoSizing.fitsByteLimit(Int.MAX_VALUE))
    }

    @Test fun us08EightBearingsAreDrawnAndMissingOrStandingDirectionIsNot() {
        listOf("N", "NE", "E", "SE", "S", "SW", "W", "NW").forEachIndexed { index, direction ->
            val input = validatePublicSightingInput(CATEGORY_MISSING_DOG, "", direction)
            assertEquals(direction, input.direction)
            assertEquals(index * Math.PI / 4, requireNotNull(sightingBearingRadians(input.direction)), 1e-10)
        }
        listOf(DIRECTION_UNKNOWN, DIRECTION_STANDING).forEach { direction ->
            val input = validatePublicSightingInput(CATEGORY_WILD_BOAR, "", direction)
            assertNull(sightingBearingRadians(input.direction))
        }
    }

    @Test fun us08ObstructionSuppressesDirectionAndInvalidDirectionsAreRejected() {
        val input = validatePublicSightingInput(CATEGORY_OBSTACLE_ON_PATH, "", "N")
        assertEquals(DIRECTION_UNKNOWN, input.direction)
        assertNull(sightingBearingRadians(input.direction))
        assertThrows(RejectedWriteException::class.java) {
            validatePublicSightingInput(CATEGORY_WILD_BOAR, "", "UP")
        }
    }
}
