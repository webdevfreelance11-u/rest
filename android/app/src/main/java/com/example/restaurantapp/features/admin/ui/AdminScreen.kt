package com.example.restaurantapp.features.admin.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Role-based staff area. Booking tables are intentionally absent. */
@Composable
fun AdminScreen(role: String) {
    val tabs = when (role) {
        "Admin" -> listOf("Dashboard", "Orders", "Menu", "Customers", "Promos", "Loyalty", "Reports", "Settings")
        "Manager" -> listOf("Dashboard", "Orders", "Menu", "Customers", "Promos", "Loyalty", "Reports")
        else -> listOf("Dashboard", "Orders")
    }
    var selected by remember { mutableStateOf(tabs.first()) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Staff Â· $role", style = MaterialTheme.typography.headlineMedium)
        ScrollableTabRow(selectedTabIndex = tabs.indexOf(selected)) {
            tabs.forEachIndexed { i, t -> Tab(selected = selected == t, onClick = { selected = t }, text = { Text(t) }) }
        }
        Spacer(Modifier.height(16.dp))
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("$selected", style = MaterialTheme.typography.titleLarge)
                Text("Admin tools are backed by the same JSON API as the customer app.", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

