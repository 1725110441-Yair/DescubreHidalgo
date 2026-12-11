package com.example.ui.viewmodel

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.DescubreHidalgoApplication

/**
 * Fábrica centralizada de ViewModels (patrón AppViewModelProvider).
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            ExplorerViewModel(
                hidalgoRepository = descubreHidalgoApplication().container.hidalgoRepository
            )
        }
        initializer {
            BudgetCalculatorViewModel()
        }
        initializer {
            TriviaViewModel()
        }
        initializer {
            FavoritesViewModel(
                hidalgoRepository = descubreHidalgoApplication().container.hidalgoRepository
            )
        }
    }
}

fun CreationExtras.descubreHidalgoApplication(): DescubreHidalgoApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as DescubreHidalgoApplication)
