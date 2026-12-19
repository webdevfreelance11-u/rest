package com.example.restaurantapp.features.cart.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.restaurantapp.javaapi.model.Dish
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.cartDataStore by preferencesDataStore("cart")

/** Cart lives on device; only totals are requested from the server. */
@Singleton
class CartStore @Inject constructor(@ApplicationContext private val context: Context) {
    private val key = intPreferencesKey("item_count")
    val count: Flow<Int> = context.cartDataStore.data.map { it[key] ?: 0 }

    suspend fun add(dish: Dish, qty: Int = 1) {
        context.cartDataStore.edit { it[key] = (it[key] ?: 0) + qty }
    }
    suspend fun clear() { context.cartDataStore.edit { it.remove(key) } }
}
