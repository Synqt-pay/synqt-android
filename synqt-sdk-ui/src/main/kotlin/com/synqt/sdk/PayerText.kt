package com.synqt.sdk

import android.content.Context
import com.synqt.sdk.internal.form.FAILURE_MESSAGES
import com.synqt.sdk.internal.form.METHOD_FORMS

/** The payer-facing name, in the phone's language where the SDK has a translation. */
public fun DirectPaymentMethod.name(context: Context): String = context.getString(checkNotNull(methodName(code)))

/** The payer-facing name in the phone's language, or null for methods the sheet does not support. */
public fun PaymentOption.name(context: Context): String? = methodName(code)?.let(context::getString)

/** What to tell the payer, in the phone's language where the SDK has a translation. [FailureReason.message] is SYNQT's own, written for the merchant. */
public fun FailureReason.payerMessage(context: Context): String = context.getString(payerMessageFor(code) ?: R.string.synqt_failure_general)

/** The string resource naming [code] for payers, or null if the sheet does not support it. */
internal fun methodName(code: String): Int? =
    METHOD_FORMS.firstOrNull { it.code == code }?.name ?: SheetAddons.methods.firstOrNull { it.code == code }?.name

/** Payer-facing wording (a string resource) for SYNQT codes whose own description is meant for the merchant. */
internal fun payerMessageFor(code: String): Int? = FAILURE_MESSAGES[code]
