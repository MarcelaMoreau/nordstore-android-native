package com.nordstore.app.model

import java.util.UUID

data class CartItem(
    val id: String = UUID.randomUUID().toString(),
    val product: Product,
    var quantity: Int = 1
) {
    val subtotal: Double get() = product.price * quantity
    val formattedSubtotal: String get() = "€%.2f".format(subtotal)
}
