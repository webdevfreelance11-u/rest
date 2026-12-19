package com.example.restaurantapp.features.account.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AccountScreen(loggedIn: Boolean, onLogin: () -> Unit, onStaff: () -> Unit, onLogout: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Account", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        if (loggedIn) {
            Text("Welcome back!")
            Text("Points balance and tier come from the server.")
            Spacer(Modifier.height(12.dp))
            listOf("Dashboard", "Orders", "Loyalty", "Profile").forEach {
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) { Text(it, Modifier.padding(16.dp)) }
            }
            TextButton(onClick = onLogout) { Text("Log out") }
        } else {
            Button(onClick = onLogin, Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Log in / Register") }
        }
        Spacer(Modifier.height(24.dp))
        TextButton(onClick = onStaff) { Text("Staff login") }
    }
}
