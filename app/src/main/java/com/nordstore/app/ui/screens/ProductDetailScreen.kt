package com.nordstore.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.nordstore.app.data.ProductRepository
import com.nordstore.app.ui.components.BadgeChip
import com.nordstore.app.ui.components.NordTopBar
import com.nordstore.app.ui.components.ProductCard
import com.nordstore.app.ui.theme.*
import com.nordstore.app.util.CartManager

@Composable
fun ProductDetailScreen(
    productId: String,
    onNavigateToProduct: (String) -> Unit,
    onNavigateToCart: () -> Unit,
    onBack: () -> Unit
) {
    val product = ProductRepository.getById(productId) ?: return
    val related = ProductRepository.getRelated(product)
    var quantity by remember { mutableIntStateOf(1) }
    var showAddedSnackbar by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(showAddedSnackbar) {
        if (showAddedSnackbar) {
            snackbarHostState.showSnackbar("Added to cart!", duration = SnackbarDuration.Short)
            showAddedSnackbar = false
        }
    }

    Scaffold(
        topBar = {
            NordTopBar(
                title = product.name,
                showBack = true,
                onBack = onBack,
                cartCount = CartManager.itemCount,
                onCartClick = onNavigateToCart
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Product image
            Box {
                AsyncImage(
                    model = product.image,
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().aspectRatio(1f)
                )
                if (product.badge != null) {
                    BadgeChip(
                        text = product.badge,
                        modifier = Modifier.padding(16.dp).align(Alignment.TopStart)
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                // Category
                Text(
                    product.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted,
                    letterSpacing = 0.5.sp
                )
                Spacer(Modifier.height(4.dp))

                // Name
                Text(product.name, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))

                // Rating
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("★ ${product.rating}", color = StarYellow, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.width(6.dp))
                    Text("${product.reviewCount} reviews", color = TextMuted, fontSize = 14.sp)
                }
                Spacer(Modifier.height(12.dp))

                // Price
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(product.formattedPrice, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    if (product.originalPrice != null) {
                        Spacer(Modifier.width(10.dp))
                        Text(
                            product.formattedOriginalPrice ?: "",
                            fontSize = 16.sp,
                            color = TextMuted,
                            textDecoration = TextDecoration.LineThrough
                        )
                        Spacer(Modifier.width(10.dp))
                        Text(
                            "Save €%.2f".format(product.savings),
                            fontSize = 14.sp,
                            color = Sale,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))

                // Description
                Text(product.description, style = MaterialTheme.typography.bodyLarge, color = TextMuted)
                Spacer(Modifier.height(20.dp))

                // Features
                Text("Features", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Spacer(Modifier.height(8.dp))
                product.features.forEach { feature ->
                    Row(modifier = Modifier.padding(vertical = 3.dp)) {
                        Text("✓", color = Success, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Text(feature, color = TextMuted, fontSize = 14.sp)
                    }
                }
                Spacer(Modifier.height(24.dp))

                // Quantity + Add to Cart
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Background
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { if (quantity > 1) quantity-- }) {
                                Icon(Icons.Default.Remove, contentDescription = "Decrease")
                            }
                            Text(quantity.toString(), fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.widthIn(min = 32.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                            IconButton(onClick = { if (quantity < 10) quantity++ }) {
                                Icon(Icons.Default.Add, contentDescription = "Increase")
                            }
                        }
                    }

                    Spacer(Modifier.width(12.dp))

                    Button(
                        onClick = {
                            CartManager.addToCart(product, quantity)
                            showAddedSnackbar = true
                        },
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary)
                    ) {
                        Text("Add to Cart — €%.2f".format(product.price * quantity), fontWeight = FontWeight.SemiBold)
                    }
                }
                Spacer(Modifier.height(20.dp))

                // Perks
                HorizontalDivider(color = Border)
                Spacer(Modifier.height(16.dp))
                listOf(
                    "→  Free shipping over €100",
                    "🏠  30-day returns",
                    "🛡  2-year warranty"
                ).forEach { perk ->
                    Text(perk, color = TextMuted, fontSize = 14.sp, modifier = Modifier.padding(vertical = 2.dp))
                }
            }

            // Related products
            if (related.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                HorizontalDivider(color = Border)
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("You might also like", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(12.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(related) { p ->
                            ProductCard(
                                product = p,
                                onClick = { onNavigateToProduct(p.id) },
                                modifier = Modifier.width(180.dp)
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}
