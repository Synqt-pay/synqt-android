package com.synqt.sdk

import com.synqt.sdk.internal.sheet.payinErrors
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class PayinErrorsTest {

    private val refused = listOf(SynqtError("INVALID_ACCOUNT_NUMBER", "account.accountNumber", "Bad account"))

    @Test
    fun sheetMessagesNameTheFieldAndCode() {
        assertEquals(listOf("account.accountNumber" to "Check the account number and try again. (INVALID_ACCOUNT_NUMBER)"), payinErrors(SynqtException(406, refused)).map { it.en() })
        // A code with no payer wording asks the payer to check the field it names; SYNQT's description is for the merchant.
        val shown = payinErrors(SynqtException(406, listOf(SynqtError("EMAIL_INVALID", "emailAddress", "Bad email")))).map { it.en() }
        assertEquals(listOf("emailAddress" to "Check this field (EMAIL_INVALID)"), shown)
        assertFalse(shown.single().second.contains("Bad email"))
    }

    @Test
    fun systemErrorIsGeneral() {
        val error = payinErrors(SynqtException(406, listOf(SynqtError("SYSTEM", null, null)))).single()
        assertEquals(null, error.attr)
        assertEquals("SYNQT could not process this payment (SYSTEM). Try again later or choose another method.", error.en().second)
    }

    @Test
    fun otherStatusesAndBadBodiesFallBack() {
        assertEquals("The payment could not be created (HTTP 406).", payinErrors(SynqtException(406, emptyList())).single().en().second)
        assertEquals("SYNQT HTTP 401", SynqtException(401, emptyList()).message)
    }

    @Test
    fun codesWithPayerWordingKeepTheCode() {
        val error = payinErrors(SynqtException(406, listOf(SynqtError("PAYMENT_PROCESS_ERROR", null, "For the merchant")))).single()
        assertEquals("Something went wrong while processing your payment. Please try again, or choose another payment method. " +
            "If it keeps happening, contact the merchant. (PAYMENT_PROCESS_ERROR)", error.en().second)
        val bare = payinErrors(SynqtException(406, listOf(SynqtError("NEW_CODE", null, "For the merchant")))).single()
        assertEquals("Your payment could not be completed. Please try again, or choose another payment method. (NEW_CODE)", bare.en().second)
    }

    @Test
    fun alreadyStartedTellsThePayerToStartAgain() {
        val error = SynqtException(409, listOf(SynqtError("PAYIN_ALREADY_STARTED", null, "This payin was already started with CAPITEC_PAY.")))
        assertEquals("This payment was already started with another payment method. Start a new payment to pay another way.", payinErrors(error).single().en().second)
    }
}
