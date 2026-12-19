package com.example.restaurantapp.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.restaurantapp.javaapi.util.CurrencyFormatter

@Composable fun PriceText(amount: Double, modifier: Modifier = Modifier) {
    Text(CurrencyFormatter.format(amount), modifier = modifier,
        style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
}

@Composable fun StatusChip(status: String) {
    val colors = when (status.lowercase()) {
        "delivered" -> listOf(androidx.compose.ui.graphics.Color(0xFFDCFCE7), androidx.compose.ui.graphics.Color(0xFF166534))
        "cancelled" -> listOf(androidx.compose.ui.graphics.Color(0xFFFEE2E2), androidx.compose.ui.graphics.Color(0xFF991B1B))
        "preparing" -> listOf(androidx.compose.ui.graphics.Color(0xFFDBEAFE), androidx.compose.ui.graphics.Color(0xFF1E40AF))
        "ready" -> listOf(androidx.compose.ui.graphics.Color(0xFFEDE9FE), androidx.compose.ui.graphics.Color(0xFF5B21B6))
        else -> listOf(androidx.compose.ui.graphics.Color(0xFFFEF3C7), androidx.compose.ui.graphics.Color(0xFF92400E))
    }
    AssistChip(onClick = {}, label = { Text(status) },
        colors = AssistChipDefaults.assistChipColors(containerColor = colors[0], labelColor = colors[1]),
        modifier = Modifier.semantics { contentDescription = "Order status: $status" })
}

@Composable fun EmptyState(message: String, action: (@Composable () -> Unit)? = null) {
    Column(Modifier.fillMaxSize().padding(32.dp), Arrangement.Center, Alignment.CenterHorizontally) {
        Text("🍽️", style = MaterialTheme.typography.displayMedium)
        Spacer(Modifier.height(8.dp))
        Text(message, style = MaterialTheme.typography.bodyLarge)
        action?.invoke()
    }
}

@Composable fun ErrorView(message: String, retry: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(32.dp), Arrangement.Center, Alignment.CenterHorizontally) {
        Text(message, color = MaterialTheme.colorScheme.error)
        Spacer(Modifier.height(12.dp))
        Button(onClick = retry, Modifier.heightIn(min = 48.dp)) { Text("Retry") }
    }
}

@Composable fun SkeletonList() {
    repeat(5) {
        Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
            Box(Modifier.fillMaxWidth().height(72.dp))
        }
    }
}
