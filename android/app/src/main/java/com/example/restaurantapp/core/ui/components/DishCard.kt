package com.example.restaurantapp.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.restaurantapp.javaapi.model.Dish
import com.example.restaurantapp.javaapi.util.CurrencyFormatter

@Composable
fun DishCard(dish: Dish, onAdd: (Dish) -> Unit, onOpen: (Dish) -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).semantics {
        contentDescription = "${dish.name}, ${CurrencyFormatter.format(dish.price)}, ${if (dish.isVeg) "vegetarian" else "non vegetarian"}"
    }, shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(model = dish.imageUrl, contentDescription = dish.name,
                contentScale = ContentScale.Crop, modifier = Modifier.size(80.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(dish.name, style = MaterialTheme.typography.titleMedium)
                Text(dish.description ?: "", style = MaterialTheme.typography.bodySmall, maxLines = 2)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(10.dp).background(
                        if (dish.isVeg) androidx.compose.ui.graphics.Color(0xFF16A34A) else androidx.compose.ui.graphics.Color(0xFFB91C1C)))
                    Spacer(Modifier.width(6.dp))
                    PriceText(dish.price)
                }
            }
            Button(onClick = { onAdd(dish) }, enabled = dish.isAvailable,
                modifier = Modifier.heightIn(min = 48.dp)) {
                Text(if (dish.isAvailable) "Add" else "Out")
            }
        }
    }
}
