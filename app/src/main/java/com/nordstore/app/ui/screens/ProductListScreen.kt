package com.nordstore.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nordstore.app.data.ProductRepository
import com.nordstore.app.model.Product
import com.nordstore.app.ui.components.NordTopBar
import com.nordstore.app.ui.components.ProductCard
import com.nordstore.app.ui.theme.TextMuted
import com.nordstore.app.util.CartManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    initialCategory: String? = null,
    onNavigateToProduct: (String) -> Unit,
    onNavigateToCart: () -> Unit,
    onBack: () -> Unit
) {
    var activeCategory by remember { mutableStateOf(initialCategory ?: "all") }
    var activeSort by remember { mutableStateOf("default") }
    var sortExpanded by remember { mutableStateOf(false) }

    val filtered = remember(activeCategory, activeSort) {
        var list = if (activeCategory == "all") ProductRepository.allProducts
        else ProductRepository.getByCategory(activeCategory)

        when (activeSort) {
            "price-asc" -> list.sortedBy { it.price }
            "price-desc" -> list.sortedByDescending { it.price }
            "rating" -> list.sortedByDescending { it.rating }
            else -> list
        }
    }

    Scaffold(
        topBar = {
            NordTopBar(
                title = "All Products",
                showBack = true,
                onBack = onBack,
                cartCount = CartManager.itemCount,
                onCartClick = onNavigateToCart
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Category filter chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = activeCategory == "all",
                    onClick = { activeCategory = "all" },
                    label = { Text("All") }
                )
                ProductRepository.categories.forEach { cat ->
                    FilterChip(
                        selected = activeCategory == cat,
                        onClick = { activeCategory = cat },
                        label = { Text(cat.replaceFirstChar { it.uppercase() }) }
                    )
                }
            }

            // Sort + count row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("${filtered.size} products", color = TextMuted, style = MaterialTheme.typography.bodySmall)

                Box {
                    TextButton(onClick = { sortExpanded = true }) {
                        Text(
                            when (activeSort) {
                                "price-asc" -> "Price ↑"
                                "price-desc" -> "Price ↓"
                                "rating" -> "Top Rated"
                                else -> "Sort"
                            }
                        )
                    }
                    DropdownMenu(expanded = sortExpanded, onDismissRequest = { sortExpanded = false }) {
                        listOf("default" to "Default", "price-asc" to "Price: Low → High", "price-desc" to "Price: High → Low", "rating" to "Top Rated").forEach { (key, label) ->
                            DropdownMenuItem(
                                text = { Text(label) },
                                onClick = { activeSort = key; sortExpanded = false }
                            )
                        }
                    }
                }
            }

            // Product grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered) { product ->
                    ProductCard(product = product, onClick = { onNavigateToProduct(product.id) })
                }
            }
        }
    }
}
