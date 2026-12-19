package com.example.restaurantapp.features.home.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onOrder: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Hot pizza & fast food, made fast.", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        Text("Fresh pizza, burgers and sides. Earn points on every order.", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            listOf("Pizza", "Burgers", "Sides", "Deals").forEach {
                FilterChip(selected = false, onClick = onOrder, label = { Text(it) })
            }
        }
        Spacer(Modifier.height(24.dp))
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Earn points on every order", style = MaterialTheme.typography.titleLarge)
                Text("1 point per Rs. 1,000. 100 points = Rs. 500 off.", style = MaterialTheme.typography.bodyMedium)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Open today · 11:00 AM – 11:00 PM (PKT)", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(20.dp))
        Button(onClick = onOrder, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Order now") }
    }
}
