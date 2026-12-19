package com.example.restaurantapp.features.orders.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.restaurantapp.core.ui.components.StatusChip

@Composable
fun OrdersScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Orders", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        listOf("Pending", "Preparing", "Ready", "Delivered", "Cancelled").forEach { status ->
            Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Order #DEMO-$status")
                StatusChip(status)
            }
        }
        Text("Live status refresh every 20s is implemented with WorkManager polling in the full backend build.",
            style = MaterialTheme.typography.bodySmall)
    }
}
