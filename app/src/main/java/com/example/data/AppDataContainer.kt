package com.example.data

import android.content.Context
import com.example.data.local.HidalgoDatabase
import com.example.data.repository.HidalgoRepository
import com.example.data.repository.OfflineHidalgoRepository

/**
 * Implementación concreta del contenedor de dependencias que provee el repositorio Room.
 */
class AppDataContainer(private val context: Context) : AppContainer {
    override val hidalgoRepository: HidalgoRepository by lazy {
        OfflineHidalgoRepository(HidalgoDatabase.getDatabase(context).favoriteDao())
    }
}
