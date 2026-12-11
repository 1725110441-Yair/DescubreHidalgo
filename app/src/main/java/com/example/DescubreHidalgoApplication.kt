package com.example

import android.app.Application
import com.example.data.AppContainer
import com.example.data.AppDataContainer

/**
 * Clase Application que inicializa el contenedor de dependencias global.
 */
class DescubreHidalgoApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
