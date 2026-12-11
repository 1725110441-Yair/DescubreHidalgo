package com.example.data.repository

import com.example.data.local.FavoritePlaceOrFood
import kotlinx.coroutines.flow.Flow

/**
 * Contrato del repositorio para gestionar lugares y platillos favoritos.
 */
interface HidalgoRepository {
    fun getAllFavoritesStream(): Flow<List<FavoritePlaceOrFood>>
    fun getFavoriteStream(id: Int): Flow<FavoritePlaceOrFood?>
    fun getFavoritesByCategoryStream(category: String): Flow<List<FavoritePlaceOrFood>>
    fun getFavoriteByNameStream(name: String): Flow<FavoritePlaceOrFood?>
    suspend fun insertFavorite(item: FavoritePlaceOrFood)
    suspend fun updateFavorite(item: FavoritePlaceOrFood)
    suspend fun deleteFavorite(item: FavoritePlaceOrFood)
}
