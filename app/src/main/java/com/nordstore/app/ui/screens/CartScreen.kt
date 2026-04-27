package com.nordstore.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nordstore.app.ui.components.CartItemRow
import com.nordstore.app.ui.components.NordTopBar
import com.nordstore.app.ui.theme.*
import com.nordstore.app.util.CartManager

@Composable
fun CartScreen(
    onNavigateToProduct: (String) -> Unit,
    onNavigateToCheckout: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            NordTopBar(title = "Your Cart", showBack = true, onBack = onBack, cartCount = CartManager.itemCount, onCartClick = {})
        }
    ) { padding ->
        if (CartManager.isEmpty) {
            // Empty state
            Column(
                modifier = Modifier.fillMaxSize().padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("🛒", fontSize = 48.sp)
                Spacer(Modifier.height(16.dp))
                Text("Your cart is empty", style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text("Looks like you haven't added anything yet.", color = TextMuted)
                Spacer(Modifier.height(24.dp))
                Button(onClick = onBack) { Text("Browse Products") }
            }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(padding)) {
                // Cart items
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    items(CartManager.items, key = { it.id }) { item ->
                        CartItemRow(
                            item = item,
                            onIncrease = { CartManager.updateQuantity(item.id, item.quantity + 1) },
                            onDecrease = { CartManager.updateQuantity(item.id, item.quantity - 1) },
                            onRemove = { CartManager.removeItem(item.id) },
                            onClick = { onNavigateToProduct(item.product.id) }
                        )
                        HorizontalDivider(color = Border)
                    }
                }

                // Order summary
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = Surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Subtotal", color = TextMuted)
                            Text(CartManager.formattedSubtotal)
                        }
                        Spacer(Modifier.height(4.dp))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Shipping", color = TextMuted)
                            Text(CartManager.formattedShipping)
                        }

                        val remaining = CartManager.amountUntilFreeShipping()
                        if (remaining > 0) {
                            Spacer(Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = AccentLight,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    "Add €%.2f more for free shipping!".format(remaining),
                                    color = Accent,
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(8.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(Modifier.height(8.dp))
                        HorizontalDivider(color = Border)
                        Spacer(Modifier.height(8.dp))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(CartManager.formattedTotal, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                        Spacer(Modifier.height(12.dp))
                        Button(
                            onClick = onNavigateToCheckout,
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Primary)
                        ) {
                            Text("Proceed to Checkout", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}
