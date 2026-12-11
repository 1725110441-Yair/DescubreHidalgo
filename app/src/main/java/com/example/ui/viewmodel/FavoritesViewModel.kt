package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.FavoritePlaceOrFood
import com.example.data.repository.HidalgoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * Estado inmutable de la pantalla Mis Favoritos / Lugares por Visitar.
 */
data class FavoritesUiState(
    val favorites: List<FavoritePlaceOrFood> = emptyList(),
    val visitedCount: Int = 0,
    val pendingBudget: Double = 0.0
)

class FavoritesViewModel(
    private val hidalgoRepository: HidalgoRepository
) : ViewModel() {

    val uiState: StateFlow<FavoritesUiState> = hidalgoRepository.getAllFavoritesStream()
        .map { items ->
            FavoritesUiState(
                favorites = items,
                visitedCount = items.count { it.visited },
                pendingBudget = items.filter { !it.visited }.sumOf { it.estimatedPrice }
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = FavoritesUiState()
        )

    suspend fun addFavorite(
        name: String,
        category: String,
        region: String,
        description: String,
        estimatedPrice: Double
    ) {
        if (name.isBlank()) return
        hidalgoRepository.insertFavorite(
            FavoritePlaceOrFood(
                name = name.trim(),
                category = category.trim().ifBlank { "Lugar por visitar" },
                region = region.trim().ifBlank { "Hidalgo" },
                description = description.trim().ifBlank { "Guardado manualmente en tu ruta hidalguense." },
                estimatedPrice = estimatedPrice.coerceAtLeast(0.0),
                visited = false
            )
        )
    }

    suspend fun toggleVisited(item: FavoritePlaceOrFood) {
        hidalgoRepository.updateFavorite(item.copy(visited = !item.visited))
    }

    suspend fun deleteFavorite(item: FavoritePlaceOrFood) {
        hidalgoRepository.deleteFavorite(item)
    }
}
