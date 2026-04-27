package com.nordstore.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nordstore.app.data.ProductRepository
import com.nordstore.app.ui.components.NordTopBar
import com.nordstore.app.ui.components.ProductCard
import com.nordstore.app.ui.theme.*
import com.nordstore.app.util.CartManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToProducts: (String?) -> Unit,
    onNavigateToProduct: (String) -> Unit,
    onNavigateToCart: () -> Unit,
    onNavigateToSearch: () -> Unit
) {
    Scaffold(
        topBar = {
            NordTopBar(
                cartCount = CartManager.itemCount,
                onCartClick = onNavigateToCart,
                onSearchClick = onNavigateToSearch
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            // Hero banner — spans full width
            item(span = { GridItemSpan(2) }) {
                HeroBanner(onShopNow = { onNavigateToProducts(null) })
            }

            // Section header
            item(span = { GridItemSpan(2) }) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Featured Products", style = MaterialTheme.typography.headlineSmall)
                    TextButton(onClick = { onNavigateToProducts(null) }) {
                        Text("View all →", color = Accent)
                    }
                }
            }

            // Featured products
            items(ProductRepository.featured) { product ->
                ProductCard(product = product, onClick = { onNavigateToProduct(product.id) })
            }

            // Categories header
            item(span = { GridItemSpan(2) }) {
                Text(
                    "Shop by Category",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }

            // Category cards
            val categories = listOf(
                Triple("Electronics", "⚡", "Audio, gadgets & tech"),
                Triple("Clothing", "👕", "Apparel & footwear"),
                Triple("Accessories", "⌚", "Watches, bags & more"),
                Triple("Lifestyle", "☕", "Home & everyday")
            )
            items(categories) { (name, icon, subtitle) ->
                CategoryCard(name = name, icon = icon, subtitle = subtitle) {
                    onNavigateToProducts(name.lowercase())
                }
            }

            // Promo banner
            item(span = { GridItemSpan(2) }) {
                PromoBanner(onClick = { onNavigateToProducts(null) })
            }

            // Bottom spacer
            item(span = { GridItemSpan(2) }) { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun HeroBanner(onShopNow: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(
                brush = Brush.linearGradient(listOf(Primary, Color(0xFF1E3A5F))),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp)
    ) {
        Column(modifier = Modifier.align(Alignment.CenterStart)) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White.copy(alpha = 0.15f)
            ) {
                Text(
                    "NEW SEASON",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
            Text("Quality essentials,", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp)
            Text("thoughtfully crafted.", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp)
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = onShopNow,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Primary)
            ) {
                Text("Shop Now", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun CategoryCard(name: String, icon: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(icon, fontSize = 28.sp)
            Spacer(Modifier.height(6.dp))
            Text(name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(subtitle, color = TextMuted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun PromoBanner(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AccentLight)
    ) {
        Column(
            modifier = Modifier.padding(24.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Free shipping on orders over €100", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(4.dp))
            Text("Plus hassle-free 30-day returns.", color = TextMuted, fontSize = 14.sp)
            Spacer(Modifier.height(16.dp))
            OutlinedButton(onClick = onClick) {
                Text("Start Shopping")
            }
        }
    }
}
