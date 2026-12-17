package com.synqt.sdk

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PayerNamesTest {
    @Test
    fun payerFacingNamesFollowTheSheetsForms() {
        assertEquals("FPX online banking", en(methodName("FPX")!!))
        assertNull(methodName("BRAND_NEW")) // the sheet cannot show it, so it has no payer-facing name
    }
}
