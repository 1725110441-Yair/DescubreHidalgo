package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Base de datos local Room con patrón Singleton thread-safe.
 */
@Database(
    entities = [FavoritePlaceOrFood::class],
    version = 1,
    exportSchema = false
)
abstract class HidalgoDatabase : RoomDatabase() {

    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile
        private var Instance: HidalgoDatabase? = null

        fun getDatabase(context: Context): HidalgoDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    HidalgoDatabase::class.java,
                    "descubre_hidalgo_database"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
