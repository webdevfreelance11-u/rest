package com.example.restaurantapp.features.orders.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.restaurantapp.javaapi.util.Validators

@Composable
fun CheckoutScreen(onPlaced: (String) -> Unit) {
    var type by remember { mutableStateOf("takeaway") }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Checkout", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        SegmentedButtons(type, { type = it })
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(name, { name = it }, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text("Phone") }, modifier = Modifier.fillMaxWidth())
        if (type == "delivery") OutlinedTextField(address, { address = it }, label = { Text("Delivery address") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Text("Payment: Cash on delivery", style = MaterialTheme.typography.bodyLarge)
        Text("Online payment — coming soon (not selectable)", style = MaterialTheme.typography.bodySmall)
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            error = when {
                !Validators.required(name) -> "Name is required."
                !Validators.phone(phone) -> "Enter a valid phone number."
                type == "delivery" && !Validators.required(address) -> "Delivery address is required."
                else -> null
            }
            if (error == null) onPlaced("ORD-${System.currentTimeMillis().toString().takeLast(8)}")
        }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Place order") }
    }
}

@Composable
private fun SegmentedButtons(value: String, onChange: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
        listOf("dinein" to "Dine-in", "takeaway" to "Takeaway", "delivery" to "Delivery").forEach { (v, label) ->
            FilterChip(selected = value == v, onClick = { onChange(v) }, label = { Text(label) })
        }
    }
}
