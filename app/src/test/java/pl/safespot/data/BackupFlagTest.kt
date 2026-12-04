package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class BackupFlagTest {
    private val manifest = listOf(
        File("app/src/main/AndroidManifest.xml"),
        File("src/main/AndroidManifest.xml"),
    ).first { it.isFile }.readText()

    @Test fun automaticBackupIsOff() {
        assertTrue(manifest.contains("android:allowBackup=\"false\""))
        assertFalse(manifest.contains("android:allowBackup=\"true\""))
    }
}
