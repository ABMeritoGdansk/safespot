package pl.safespot.data

const val MAX_PHOTO_BYTES = 1_000_000

object PhotoSizing {
    fun fitsByteLimit(byteCount: Int): Boolean = byteCount in 1..MAX_PHOTO_BYTES

    val longestSideSteps = listOf(1600, 1280, 960, 640)
    val jpegQualitySteps = listOf(85, 70, 55)

    fun sampleSizeFor(width: Int, height: Int, targetLongestSide: Int): Int {
        val longestSide = maxOf(width, height)
        var sampleSize = 1
        while (longestSide / (sampleSize * 2) >= targetLongestSide) {
            sampleSize *= 2
        }
        return sampleSize
    }

    fun scaleFactorFor(width: Int, height: Int, targetLongestSide: Int): Float {
        val longestSide = maxOf(width, height)
        if (longestSide <= targetLongestSide) {
            return 1f
        }
        return targetLongestSide.toFloat() / longestSide.toFloat()
    }
}
