package com.example.restaurantapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.restaurantapp.core.ui.theme.RestaurantTheme
import com.example.restaurantapp.features.account.ui.AccountScreen
import com.example.restaurantapp.features.admin.ui.AdminScreen
import com.example.restaurantapp.features.auth.ui.AuthScreen
import com.example.restaurantapp.features.cart.ui.CartScreen
import com.example.restaurantapp.features.catalog.ui.MenuScreen
import com.example.restaurantapp.features.home.ui.HomeScreen
import com.example.restaurantapp.features.orders.ui.CheckoutScreen
import com.example.restaurantapp.features.orders.ui.OrdersScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RestaurantTheme { AppRoot() } }
    }
}

@Composable
private fun AppRoot() {
    var tab by remember { mutableIntStateOf(0) }
    var screen by remember { mutableStateOf("main") } // main | auth | admin | checkout | confirmation | orders
    var loggedIn by remember { mutableStateOf(false) }
    var staffRole by remember { mutableStateOf("Staff") }
    var orderNumber by remember { mutableStateOf("") }

    when (screen) {
        "auth" -> AuthScreen(isAdmin = false, onSuccess = { loggedIn = true; screen = "main"; tab = 4 })
        "staff" -> AuthScreen(isAdmin = true, onSuccess = { screen = "admin" })
        "admin" -> AdminScreen(staffRole)
        "checkout" -> CheckoutScreen { orderNumber = it; screen = "confirmation" }
        "confirmation" -> Column(Modifier.fillMaxSize().padding(24.dp)) {
            Text("Order placed!", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(12.dp))
            Text("Order number: $orderNumber")
            Spacer(Modifier.height(16.dp))
            StatusTimeline()
            Button(onClick = { screen = "main"; tab = 0 }) { Text("Back to home") }
        }
        "orders" -> OrdersScreen()
        else -> MainScaffold(tab, { tab = it },
            onCheckout = { screen = "checkout" },
            onLogin = { screen = "auth" },
            onStaff = { screen = "staff" },
            onLogout = { loggedIn = false },
            loggedIn = loggedIn)
    }
}

@Composable
private fun StatusTimeline() {
    listOf("Pending", "Preparing", "Ready", "Delivered").forEach {
        Row(Modifier.padding(vertical = 4.dp)) { Text("• $it") }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainScaffold(
    tab: Int, onTab: (Int) -> Unit, onCheckout: () -> Unit, onLogin: () -> Unit,
    onStaff: () -> Unit, onLogout: () -> Unit, loggedIn: Boolean,
) {
    Scaffold(bottomBar = {
        NavigationBar {
            val items = listOf("Home", "Menu", "Offers", "Cart", "Account")
            val icons = listOf("🏠", "🍕", "🏷️", "🛒", "👤")
            items.forEachIndexed { i, label ->
                NavigationBarItem(selected = tab == i, onClick = { onTab(i) },
                    icon = { Text(icons[i]) }, label = { Text(label) })
            }
        }
    }) { pad ->
        Box(Modifier.padding(pad)) {
            when (tab) {
                0 -> HomeScreen(onOrder = { onTab(1) })
                1 -> MenuScreen()
                2 -> OffersScreen()
                3 -> CartScreen(onCheckout = onCheckout)
                4 -> AccountScreen(loggedIn, onLogin, onStaff, onLogout)
            }
        }
    }
}

@Composable
private fun OffersScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Offers", style = MaterialTheme.typography.headlineMedium)
        listOf("WELCOME10 – 10% off", "FREESHIP – Free delivery", "FAMILY500 – Rs. 500 off").forEach {
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(it); Button(onClick = {}) { Text("Copy") }
                }
            }
        }
    }
}
