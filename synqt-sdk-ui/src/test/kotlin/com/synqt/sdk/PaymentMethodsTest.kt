package com.synqt.sdk

import com.synqt.sdk.internal.form.METHOD_FORMS
import com.synqt.sdk.internal.sheet.APP_PACKAGES
import com.synqt.sdk.internal.sheet.appLinks
import com.synqt.sdk.internal.sheet.timeLeft
import com.synqt.sdk.internal.webapp.isReturn
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PaymentMethodsTest {

    @Test
    fun everyPaymentAppIsVisibleToTheSheet() {
        // Without a <queries> entry Android 11+ hides the app, and the sheet would always fall back to the browser.
        val manifest = java.io.File("src/main/AndroidManifest.xml").readText()
        APP_PACKAGES.values.forEach { assertTrue("$it is not in <queries>", manifest.contains("<package android:name=\"$it\" />")) }
        assertTrue(APP_PACKAGES.keys.all { code -> METHOD_FORMS.any { it.code == code } })
    }

    @Test
    fun appLinksFallBackToTheAppsOwnScheme() {
        assertEquals(listOf("https://pos.snapscan.io/qr/abc?id=1", "snapscan://pos.snapscan.io/qr/abc?id=1"), appLinks("https://pos.snapscan.io/qr/abc?id=1", "snapscan"))
        assertEquals(listOf("https://www.zapper.com/payWithZapper?qr=1"), appLinks("https://www.zapper.com/payWithZapper?qr=1", null))
    }

    @Test
    fun timeLeftCountsDownToTheExpiry() {
        val now = java.time.Instant.parse("2026-10-27T13:16:32Z")
        assertEquals("01:59:17", timeLeft("2026-10-27T15:15:49.725253752Z", now))
        assertEquals("", timeLeft("2026-10-27T13:00:00Z", now))
        assertNull(timeLeft("not a time", now))
    }

    @Test
    fun failureReasonsHaveAPayerMessage() {
        // FailureReason.payerMessage(context) resolves these; codes without wording fall back to synqt_failure_general.
        assertTrue(en(payerMessageFor("PAYMENT_PROCESS_ERROR")!!).startsWith("Something went wrong while processing your payment."))
        assertNull(payerMessageFor("NEW_CODE"))
        assertEquals("Your payment could not be completed. Please try again, or choose another payment method.", en(R.string.synqt_failure_general))
    }

    @Test
    fun returnUrlMatchesItsPathOnly() {
        val back = "https://x.io/return"
        assertTrue(isReturn("https://x.io/return?idPayin=1", back))
        assertFalse(isReturn("https://x.io/returned", back))
        assertFalse(isReturn("https://evil.io/return", back))
    }
}
