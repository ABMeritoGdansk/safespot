package pl.safespot.data

import org.junit.Assert.assertEquals
import org.junit.Test

class PhotoSizingTest {
    @Test fun largePhotoIsHalvedUntilJustAboveTarget() {
        assertEquals(2, PhotoSizing.sampleSizeFor(4000, 3000, 1600))
        assertEquals(4, PhotoSizing.sampleSizeFor(6400, 4800, 1600))
    }

    @Test fun smallPhotoIsDecodedAtFullSize() {
        assertEquals(1, PhotoSizing.sampleSizeFor(1000, 800, 1600))
        assertEquals(1, PhotoSizing.sampleSizeFor(800, 1000, 1600))
    }

    @Test fun portraitAndLandscapeUseLongestSide() {
        assertEquals(0.8f, PhotoSizing.scaleFactorFor(2000, 1500, 1600), 0.0001f)
        assertEquals(0.8f, PhotoSizing.scaleFactorFor(1500, 2000, 1600), 0.0001f)
    }

    @Test fun photoWithinLimitIsNotUpscaled() {
        assertEquals(1f, PhotoSizing.scaleFactorFor(1200, 900, 1600), 0f)
    }
}
