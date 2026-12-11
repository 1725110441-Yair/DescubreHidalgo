package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad de Room que representa un platillo típico o lugar de Hidalgo
 * guardado en la lista de favoritos / lugares por visitar del usuario.
 */
@Entity(tableName = "favorites")
data class FavoritePlaceOrFood(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val category: String,
    val region: String,
    val description: String,
    val estimatedPrice: Double,
    val visited: Boolean = false
)
