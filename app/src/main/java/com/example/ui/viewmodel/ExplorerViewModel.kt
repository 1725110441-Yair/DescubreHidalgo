package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.datasource.HidalgoDataSource
import com.example.data.local.FavoritePlaceOrFood
import com.example.data.model.HidalgoCategory
import com.example.data.model.HidalgoItem
import com.example.data.repository.HidalgoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.text.Normalizer

/**
 * Estado inmutable de la pantalla Explorador de Comidas y Lugares.
 */
data class ExplorerUiState(
    val selectedCategory: HidalgoCategory? = null,
    val searchQuery: String = "",
    val catalogItems: List<HidalgoItem> = HidalgoDataSource.catalogItems,
    val expandedIds: Set<String> = emptySet(),
    val savedFavoriteNames: Set<String> = emptySet()
) {
    val filteredItems: List<HidalgoItem>
        get() {
            val byCategory = if (selectedCategory == null) {
                catalogItems
            } else {
                catalogItems.filter { it.category == selectedCategory }
            }
            val normalizedQuery = searchQuery.trim().normalizeForSearch()
            if (normalizedQuery.isEmpty()) return byCategory
            return byCategory.filter { item ->
                item.name.normalizeForSearch().contains(normalizedQuery) ||
                    item.region.normalizeForSearch().contains(normalizedQuery) ||
                    item.shortDescription.normalizeForSearch().contains(normalizedQuery)
            }
        }
}

private fun String.normalizeForSearch(): String {
    val decomposed = Normalizer.normalize(this, Normalizer.Form.NFD)
    return decomposed.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "").lowercase()
}

class ExplorerViewModel(
    private val hidalgoRepository: HidalgoRepository
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow<HidalgoCategory?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _expandedIds = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<ExplorerUiState> = combine(
        _selectedCategory,
        _searchQuery,
        _expandedIds,
        hidalgoRepository.getAllFavoritesStream()
    ) { category, query, expanded, favorites ->
        ExplorerUiState(
            selectedCategory = category,
            searchQuery = query,
            catalogItems = HidalgoDataSource.catalogItems,
            expandedIds = expanded,
            savedFavoriteNames = favorites.map { it.name }.toSet()
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ExplorerUiState()
    )

    fun selectCategory(category: HidalgoCategory?) {
        _selectedCategory.value = category
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun toggleExpanded(itemId: String) {
        _expandedIds.update { current ->
            if (itemId in current) current - itemId else current + itemId
        }
    }

    suspend fun toggleFavorite(item: HidalgoItem) {
        val existing = hidalgoRepository.getFavoriteByNameStream(item.name).first()
        if (existing != null) {
            hidalgoRepository.deleteFavorite(existing)
        } else {
            hidalgoRepository.insertFavorite(
                FavoritePlaceOrFood(
                    name = item.name,
                    category = item.category.label,
                    region = item.region,
                    description = item.shortDescription,
                    estimatedPrice = item.estimatedPrice,
                    visited = false
                )
            )
        }
    }
}
