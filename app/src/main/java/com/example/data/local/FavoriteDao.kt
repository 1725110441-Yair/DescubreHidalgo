package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones CRUD sobre la tabla de favoritos de Hidalgo.
 */
@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: FavoritePlaceOrFood)

    @Update
    suspend fun update(item: FavoritePlaceOrFood)

    @Delete
    suspend fun delete(item: FavoritePlaceOrFood)

    @Query("SELECT * FROM favorites ORDER BY visited ASC, name ASC")
    fun getAllFavorites(): Flow<List<FavoritePlaceOrFood>>

    @Query("SELECT * FROM favorites WHERE id = :id")
    fun getFavorite(id: Int): Flow<FavoritePlaceOrFood?>

    @Query("SELECT * FROM favorites WHERE category = :category ORDER BY name ASC")
    fun getFavoritesByCategory(category: String): Flow<List<FavoritePlaceOrFood>>

    @Query("SELECT * FROM favorites WHERE name = :name LIMIT 1")
    fun getFavoriteByName(name: String): Flow<FavoritePlaceOrFood?>
}
