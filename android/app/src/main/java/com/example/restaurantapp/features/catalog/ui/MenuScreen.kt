package com.example.restaurantapp.features.catalog.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.restaurantapp.core.ui.components.DishCard
import com.example.restaurantapp.core.ui.components.EmptyState
import com.example.restaurantapp.core.ui.components.ErrorView
import com.example.restaurantapp.core.ui.components.SkeletonList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(vm: CatalogViewModel = hiltViewModel(), onOpenDish: (Int) -> Unit = {}) {
    val state by vm.state.collectAsState()
    LaunchedEffect(Unit) { vm.load() }

    Scaffold(topBar = { TopAppBar(title = { Text("Menu") }) }) { pad ->
        Column(Modifier.padding(pad).padding(horizontal = 12.dp)) {
            OutlinedTextField(value = state.query, onValueChange = vm::setQuery,
                label = { Text("Search dishes") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                FilterChip(selected = state.veg == null, onClick = { vm.setVeg(null) }, label = { Text("All") })
                Spacer(Modifier.width(6.dp))
                FilterChip(selected = state.veg == "veg", onClick = { vm.setVeg("veg") }, label = { Text("Veg") })
                Spacer(Modifier.width(6.dp))
                FilterChip(selected = state.veg == "nonveg", onClick = { vm.setVeg("nonveg") }, label = { Text("Non-veg") })
            }
            Text("Showing ${state.dishes.size} items · Max Rs. ${state.maxPrice.toInt()}")
            Button(onClick = vm::reset, modifier = Modifier.heightIn(min = 48.dp)) { Text("Reset") }

            when {
                state.loading -> SkeletonList()
                state.error != null -> ErrorView(state.error!!, vm::load)
                state.dishes.isEmpty() -> EmptyState("No dishes found. Try adjusting filters.", { Button(vm::reset) { Text("Reset filters") } })
                else -> LazyColumn(Modifier.fillMaxSize()) {
                    items(state.dishes, key = { it.id }) { dish ->
                        DishCard(dish, vm::add, { onOpenDish(it.id) })
                    }
                }
            }
        }
    }
}
