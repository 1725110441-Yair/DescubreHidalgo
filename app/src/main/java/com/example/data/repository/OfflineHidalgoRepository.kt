package com.example.data.repository

import com.example.data.local.FavoriteDao
import com.example.data.local.FavoritePlaceOrFood
import kotlinx.coroutines.flow.Flow

/**
 * Implementación offline del repositorio respaldada por Room (FavoriteDao).
 */
class OfflineHidalgoRepository(
    private val favoriteDao: FavoriteDao
) : HidalgoRepository {

    override fun getAllFavoritesStream(): Flow<List<FavoritePlaceOrFood>> =
        favoriteDao.getAllFavorites()

    override fun getFavoriteStream(id: Int): Flow<FavoritePlaceOrFood?> =
        favoriteDao.getFavorite(id)

    override fun getFavoritesByCategoryStream(category: String): Flow<List<FavoritePlaceOrFood>> =
        favoriteDao.getFavoritesByCategory(category)

    override fun getFavoriteByNameStream(name: String): Flow<FavoritePlaceOrFood?> =
        favoriteDao.getFavoriteByName(name)

    override suspend fun insertFavorite(item: FavoritePlaceOrFood) =
        favoriteDao.insert(item)

    override suspend fun updateFavorite(item: FavoritePlaceOrFood) =
        favoriteDao.update(item)

    override suspend fun deleteFavorite(item: FavoritePlaceOrFood) =
        favoriteDao.delete(item)
}
