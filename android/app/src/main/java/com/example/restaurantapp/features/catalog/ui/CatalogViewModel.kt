package com.example.restaurantapp.features.catalog.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantapp.features.cart.data.CartStore
import com.example.restaurantapp.javaapi.model.Dish
import com.example.restaurantapp.javaapi.repo.CatalogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

data class CatalogUiState(
    val dishes: List<Dish> = emptyList(),
    val loading: Boolean = true,
    val error: String? = null,
    val query: String = "",
    val veg: String? = null,
    val maxPrice: Double = 6000.0,
)

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val repo: CatalogRepository,
    private val cart: CartStore,
) : ViewModel() {
    private val _state = MutableStateFlow(CatalogUiState())
    val state: StateFlow<CatalogUiState> = _state
    private var loadJob: Job? = null

    fun load() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, error = null)
            try {
                val s = _state.value
                // Retrofit's execute() blocks, so it must run off the main thread.
                val list = withContext(Dispatchers.IO) {
                    repo.menu(s.query.ifBlank { null }, null, s.veg, null, s.maxPrice)
                }
                _state.value = _state.value.copy(dishes = list, loading = false)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = _state.value.copy(loading = false, error = e.message ?: "Could not load menu")
            }
        }
    }
    fun setQuery(q: String) { _state.value = _state.value.copy(query = q); load() }
    fun setVeg(v: String?) { _state.value = _state.value.copy(veg = v); load() }
    fun setMaxPrice(v: Double) { _state.value = _state.value.copy(maxPrice = v); load() }
    fun reset() { _state.value = CatalogUiState(); load() }
    fun add(dish: Dish) { viewModelScope.launch { cart.add(dish) } }
}
