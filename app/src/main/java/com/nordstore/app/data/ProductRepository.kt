package com.nordstore.app.data

import com.nordstore.app.model.Product

object ProductRepository {

    val allProducts = listOf(
        Product(
            id = "1", name = "Wireless Noise-Cancelling Headphones",
            slug = "wireless-nc-headphones", price = 249.99, originalPrice = 299.99,
            category = "electronics",
            image = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=300&q=80",
            description = "Premium wireless headphones with active noise cancellation, 30-hour battery life, and ultra-comfortable memory foam ear cushions.",
            features = listOf("Active Noise Cancellation", "30-hour battery", "Bluetooth 5.2", "Memory foam cushions", "Foldable design"),
            rating = 4.7, reviewCount = 1284, badge = "Best Seller"
        ),
        Product(
            id = "2", name = "Minimalist Leather Watch",
            slug = "minimalist-leather-watch", price = 159.00,
            category = "accessories",
            image = "https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=300&q=80",
            description = "A beautifully crafted minimalist watch with genuine Italian leather strap and sapphire crystal glass.",
            features = listOf("Japanese quartz movement", "Sapphire crystal glass", "Italian leather strap", "Water resistant 50m", "2-year warranty"),
            rating = 4.5, reviewCount = 832
        ),
        Product(
            id = "3", name = "Organic Cotton Hoodie",
            slug = "organic-cotton-hoodie", price = 79.95, originalPrice = 95.00,
            category = "clothing",
            image = "https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=300&q=80",
            description = "Ultra-soft organic cotton hoodie made from 100% GOTS-certified organic cotton. Relaxed fit with a cozy brushed fleece interior.",
            features = listOf("100% organic cotton", "Brushed fleece interior", "Relaxed fit", "Kangaroo pocket", "Ribbed cuffs & hem"),
            rating = 4.8, reviewCount = 2156, badge = "Eco Friendly"
        ),
        Product(
            id = "4", name = "Smart Water Bottle",
            slug = "smart-water-bottle", price = 44.99,
            category = "lifestyle",
            image = "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=300&q=80",
            description = "Stay hydrated with this smart water bottle that tracks your water intake. LED temperature display and vacuum insulation.",
            features = listOf("Hydration tracking", "LED temperature display", "Vacuum insulated", "BPA-free", "500ml capacity"),
            rating = 4.3, reviewCount = 567, badge = "New"
        ),
        Product(
            id = "5", name = "Portable Bluetooth Speaker",
            slug = "portable-bluetooth-speaker", price = 89.99, originalPrice = 119.99,
            category = "electronics",
            image = "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=300&q=80",
            description = "Compact yet powerful Bluetooth speaker with 360° immersive sound. IP67 waterproof and dustproof.",
            features = listOf("360° sound", "IP67 waterproof", "15-hour battery", "USB-C charging", "Built-in microphone"),
            rating = 4.6, reviewCount = 943, badge = "Sale"
        ),
        Product(
            id = "6", name = "Ceramic Pour-Over Coffee Set",
            slug = "ceramic-pourover-coffee-set", price = 62.00,
            category = "lifestyle",
            image = "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=300&q=80",
            description = "Handcrafted ceramic pour-over dripper and carafe set. Spiral ridge design ensures optimal water flow.",
            features = listOf("Handcrafted ceramic", "Spiral ridge design", "600ml carafe", "Includes 50 filters", "Dishwasher safe"),
            rating = 4.9, reviewCount = 421, badge = "Top Rated"
        ),
        Product(
            id = "7", name = "Running Sneakers Ultra",
            slug = "running-sneakers-ultra", price = 134.99, originalPrice = 169.99,
            category = "clothing",
            image = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=300&q=80",
            description = "Engineered for serious runners. Responsive foam midsole, breathable knit upper, and carbon fiber plate.",
            features = listOf("Responsive foam midsole", "Carbon fiber plate", "Breathable knit upper", "215g weight", "Reflective details"),
            rating = 4.4, reviewCount = 1876, badge = "Sale"
        ),
        Product(
            id = "8", name = "Canvas Backpack — 25L",
            slug = "canvas-backpack-25l", price = 89.00,
            category = "accessories",
            image = "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=600&q=80",
            thumbnail = "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=300&q=80",
            description = "Durable waxed canvas backpack with leather trim. Padded 15\" laptop compartment and water-resistant coating.",
            features = listOf("Waxed canvas", "15\" laptop sleeve", "Water-resistant", "Leather trim", "YKK zippers"),
            rating = 4.6, reviewCount = 738
        )
    )

    val categories get() = allProducts.map { it.category }.distinct()
    val featured get() = allProducts.filter { it.badge != null }

    fun getById(id: String) = allProducts.find { it.id == id }
    fun getByCategory(category: String) = allProducts.filter { it.category == category }
    fun getRelated(product: Product, limit: Int = 3) =
        allProducts.filter { it.category == product.category && it.id != product.id }.take(limit)

    fun search(query: String): List<Product> {
        val q = query.lowercase()
        return allProducts.filter {
            it.name.lowercase().contains(q) || it.description.lowercase().contains(q) || it.category.lowercase().contains(q)
        }
    }
}
