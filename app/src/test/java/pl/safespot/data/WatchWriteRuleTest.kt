package pl.safespot.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class WatchWriteRuleTest {
    private val rules = listOf(File("firebase/firestore.rules"), File("../firebase/firestore.rules"))
        .first { it.isFile }
        .readText()

    @Test fun watchWriteNeedsDeviceProofAndDoesNotAskForAnAccount() {
        val proof = rules.substringAfter("match /watchProofs/{installId}").substringBefore("match /watches/")
        val watch = rules.substringAfter("function validWatch").substringBefore("match /watchProofs/")
        assertTrue(proof.contains("allow read, update, delete: if false"))
        assertTrue(proof.contains("secret.matches('^[0-9a-f]{64}$')"))
        assertTrue(watch.contains("data.proof.matches('^[0-9a-f]{64}$')"))
        assertTrue(watch.contains("watchProofs/$(installId)).data.secret == data.proof"))
        assertFalse(watch.contains("request.auth"))
        assertFalse(rules.substringAfter("match /watches/").contains("request.auth"))
    }
}
