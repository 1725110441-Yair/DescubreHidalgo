package com.example.data

import com.example.data.repository.HidalgoRepository

/**
 * Contenedor de dependencias de la aplicación para inyección manual en ViewModels.
 */
interface AppContainer {
    val hidalgoRepository: HidalgoRepository
}
