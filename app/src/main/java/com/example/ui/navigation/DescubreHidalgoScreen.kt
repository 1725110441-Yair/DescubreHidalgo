package com.example.ui.navigation

import androidx.annotation.StringRes
import com.example.R

/**
 * Enum de rutas para Navigation Compose (estilo Cupcake).
 * La ruta [Secreto] es oculta y solo se accede mediante el Easter Egg en la TopAppBar.
 */
enum class DescubreHidalgoScreen(@StringRes val titleRes: Int) {
    Inicio(titleRes = R.string.nav_home),
    Explorador(titleRes = R.string.nav_explorer),
    Calculadora(titleRes = R.string.nav_calculator),
    Trivia(titleRes = R.string.nav_trivia),
    Favoritos(titleRes = R.string.nav_favorites),
    Secreto(titleRes = R.string.nav_secret)
}
