package com.nordstore.app.model

data class Product(
    val id: String,
    val name: String,
    val slug: String,
    val price: Double,
    val originalPrice: Double? = null,
    val category: String,
    val image: String,
    val thumbnail: String,
    val description: String,
    val features: List<String>,
    val rating: Double,
    val reviewCount: Int,
    val inStock: Boolean = true,
    val badge: String? = null
) {
    val savings: Double? get() = originalPrice?.let { it - price }
    val formattedPrice: String get() = "€%.2f".format(price)
    val formattedOriginalPrice: String? get() = originalPrice?.let { "€%.2f".format(it) }
}
