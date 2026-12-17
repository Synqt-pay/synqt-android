package com.synqt.sdk

import com.synqt.sdk.addon.SheetMethod
import com.synqt.sdk.addon.SynqtAddonApi
import com.synqt.sdk.internal.form.METHOD_FORMS

/** Methods [Payin.presentPaymentSheet] can collect details for. Offer only those [Payin.availablePaymentOptions] also returns. */
public val Synqt.Companion.directPaymentMethods: List<DirectPaymentMethod>
    get() = (METHOD_FORMS.map { it.code } + SheetAddons.methods.map { it.code }).map(::DirectPaymentMethod)

/** Adds an add-on's method, such as the card add-on's CARD, to the sheet. Once is enough; adding it again replaces it. */
@SynqtAddonApi
public fun Synqt.Companion.addMethod(method: SheetMethod) {
    require(METHOD_FORMS.none { it.code == method.code }) { "${method.code} is already built in" }
    SheetAddons.add(method)
}

/** The add-on methods registered with [addMethod]. */
internal object SheetAddons {
    private val added = mutableListOf<SheetMethod>()

    val methods: List<SheetMethod> get() = synchronized(added) { added.toList() }

    fun add(method: SheetMethod) = synchronized(added) { added.removeAll { it.code == method.code }; added += method }
}
