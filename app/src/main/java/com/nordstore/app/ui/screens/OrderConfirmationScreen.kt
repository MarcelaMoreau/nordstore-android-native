package com.nordstore.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nordstore.app.ui.theme.*

@Composable
fun OrderConfirmationScreen(
    orderId: String,
    email: String,
    onContinueShopping: () -> Unit,
    onBackToHome: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            shape = CircleShape,
            color = Color(0xFFD1FAE5),
            modifier = Modifier.size(72.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Text("✓", color = Success, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(24.dp))
        Text("Order Confirmed!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text("Order #$orderId", color = TextMuted, fontSize = 14.sp)
        Spacer(Modifier.height(12.dp))
        Text("A confirmation email has been sent to $email.", textAlign = TextAlign.Center, color = TextMuted)

        Spacer(Modifier.height(16.dp))
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = AccentLight,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "This is a demo — no real order was placed.",
                color = TextMuted,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(12.dp)
            )
        }

        Spacer(Modifier.height(32.dp))
        Button(
            onClick = onContinueShopping,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Primary)
        ) {
            Text("Continue Shopping")
        }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onBackToHome, modifier = Modifier.fillMaxWidth()) {
            Text("Back to Home")
        }
    }
}
