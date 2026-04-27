package com.nordstore.app.util

import androidx.compose.runtime.mutableStateListOf
import com.nordstore.app.model.CartItem
import com.nordstore.app.model.Product

object CartManager {

    private val _items = mutableStateListOf<CartItem>()
    val items: List<CartItem> get() = _items.toList()

    val itemCount: Int get() = _items.sumOf { it.quantity }
    val subtotal: Double get() = _items.sumOf { it.subtotal }
    val shippingCost: Double get() = if (subtotal >= 100.0) 0.0 else 4.99
    val total: Double get() = subtotal + shippingCost
    val isEmpty: Boolean get() = _items.isEmpty()

    val formattedSubtotal get() = "€%.2f".format(subtotal)
    val formattedShipping get() = if (shippingCost == 0.0) "Free" else "€%.2f".format(shippingCost)
    val formattedTotal get() = "€%.2f".format(total)

    fun addToCart(product: Product, quantity: Int = 1) {
        val idx = _items.indexOfFirst { it.product.id == product.id }
        if (idx >= 0) {
            val existing = _items[idx]
            _items[idx] = existing.copy(quantity = existing.quantity + quantity)
        } else {
            _items.add(CartItem(product = product, quantity = quantity))
        }
    }

    fun updateQuantity(cartItemId: String, quantity: Int) {
        val idx = _items.indexOfFirst { it.id == cartItemId }
        if (idx >= 0) {
            if (quantity <= 0) {
                _items.removeAt(idx)
            } else {
                _items[idx] = _items[idx].copy(quantity = quantity)
            }
        }
    }

    fun removeItem(cartItemId: String) {
        _items.removeAll { it.id == cartItemId }
    }

    fun clear() {
        _items.clear()
    }

    fun amountUntilFreeShipping(): Double {
        val remaining = 100.0 - subtotal
        return if (remaining > 0) remaining else 0.0
    }
}
