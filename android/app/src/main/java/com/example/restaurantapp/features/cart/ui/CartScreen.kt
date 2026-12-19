package com.example.restaurantapp.features.cart.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.restaurantapp.features.cart.data.CartStore
import com.example.restaurantapp.core.ui.components.EmptyState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember

@Composable
fun CartScreen(onCheckout: () -> Unit) {
    val context = LocalContext.current
    val store = remember { CartStore(context) }
    val count by store.count.collectAsState(initial = 0)
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Your cart", style = MaterialTheme.typography.headlineMedium)
        if (count == 0) {
            EmptyState("Your cart is empty. Add something tasty from the menu.")
        } else {
            Text("$count item(s) in your cart", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(value = "", onValueChange = {}, label = { Text("Promo code (validated by server)") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            Text("$count item(s) in your cart", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(16.dp))
            Button(onClick = onCheckout, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Proceed to checkout") }
        }
    }
}