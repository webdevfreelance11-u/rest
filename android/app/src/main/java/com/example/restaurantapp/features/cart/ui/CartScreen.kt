package com.example.restaurantapp.features.cart.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.restaurantapp.features.cart.data.CartStore
import com.example.restaurantapp.core.ui.components.EmptyState

@Composable
fun CartScreen(onCheckout: () -> Unit) {
    val store = remember { CartStore(LocalContext.current) }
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
            Text("Subtotal, discount, tax and delivery are calculated by the server at checkout.", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(16.dp))
            Button(onClick = onCheckout, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Proceed to checkout") }
        }
    }
}
