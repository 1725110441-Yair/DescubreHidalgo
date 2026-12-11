package com.example.ui.navigation

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.data.model.HidalgoCategory
import com.example.ui.components.HidalgoTopAppBar
import com.example.ui.screens.BudgetCalculatorScreen
import com.example.ui.screens.ExplorerScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SecretScreen
import com.example.ui.screens.TriviaScreen
import com.example.ui.viewmodel.AppViewModelProvider
import com.example.ui.viewmodel.BudgetCalculatorViewModel
import com.example.ui.viewmodel.ExplorerViewModel
import com.example.ui.viewmodel.FavoritesViewModel
import com.example.ui.viewmodel.TriviaViewModel

/**
 * Contenedor raíz de navegación (NavHost + Scaffold con HidalgoTopAppBar).
 */
@Composable
fun DescubreHidalgoApp(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: DescubreHidalgoScreen.Inicio.name
    val currentScreen = DescubreHidalgoScreen.entries.firstOrNull {
        it.name == currentRoute.substringBefore("?")
    } ?: DescubreHidalgoScreen.Inicio

    val explorerViewModel: ExplorerViewModel = viewModel(factory = AppViewModelProvider.Factory)
    val calculatorViewModel: BudgetCalculatorViewModel = viewModel(factory = AppViewModelProvider.Factory)
    val triviaViewModel: TriviaViewModel = viewModel(factory = AppViewModelProvider.Factory)
    val favoritesViewModel: FavoritesViewModel = viewModel(factory = AppViewModelProvider.Factory)

    val explorerUiState by explorerViewModel.uiState.collectAsStateWithLifecycle()
    val calculatorUiState by calculatorViewModel.uiState.collectAsStateWithLifecycle()
    val triviaUiState by triviaViewModel.uiState.collectAsStateWithLifecycle()
    val favoritesUiState by favoritesViewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            HidalgoTopAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                onNavigateUp = { navController.navigateUp() },
                onShareClick = {
                    shareText(
                        context = context,
                        text = "¡Te recomiendo visitar Hidalgo! Prueba los pastes de Real del Monte, la barbacoa de Actopan, los Prismas Basálticos de Huasca y las Grutas de Tolantongo."
                    )
                },
                onEasterEggTriggered = {
                    navController.navigate(DescubreHidalgoScreen.Secreto.name) {
                        launchSingleTop = true
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = DescubreHidalgoScreen.Inicio.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = DescubreHidalgoScreen.Inicio.name) {
                HomeScreen(
                    favoritesCount = favoritesUiState.favorites.size,
                    onOpenGastronomy = {
                        explorerViewModel.selectCategory(HidalgoCategory.GASTRONOMIA)
                        navController.navigate(DescubreHidalgoScreen.Explorador.name)
                    },
                    onOpenMagicTowns = {
                        explorerViewModel.selectCategory(HidalgoCategory.PUEBLOS_MAGICOS)
                        navController.navigate(DescubreHidalgoScreen.Explorador.name)
                    },
                    onOpenNaturalAttractions = {
                        explorerViewModel.selectCategory(HidalgoCategory.ATRACTIVOS)
                        navController.navigate(DescubreHidalgoScreen.Explorador.name)
                    },
                    onOpenCalculator = {
                        navController.navigate(DescubreHidalgoScreen.Calculadora.name)
                    },
                    onOpenTrivia = {
                        navController.navigate(DescubreHidalgoScreen.Trivia.name)
                    },
                    onOpenFavorites = {
                        navController.navigate(DescubreHidalgoScreen.Favoritos.name)
                    },
                    onShareRecommendations = {
                        shareText(
                            context = context,
                            text = "Descubre Hidalgo conmigo: Pastes, Barbacoa, Zacahuil, Real del Monte, Huasca de Ocampo, Prismas Basálticos y Grutas de Tolantongo."
                        )
                    }
                )
            }

            composable(route = DescubreHidalgoScreen.Explorador.name) {
                ExplorerScreen(
                    uiState = explorerUiState,
                    onSearchQueryChanged = explorerViewModel::onSearchQueryChanged,
                    onSelectCategory = explorerViewModel::selectCategory,
                    onToggleExpanded = explorerViewModel::toggleExpanded,
                    onToggleFavorite = explorerViewModel::toggleFavorite,
                    onShareItem = { item ->
                        shareText(
                            context = context,
                            text = "Recomendación en Hidalgo: ${item.name} (${item.region}) — ${item.shortDescription}"
                        )
                    }
                )
            }

            composable(route = DescubreHidalgoScreen.Calculadora.name) {
                BudgetCalculatorScreen(
                    uiState = calculatorUiState,
                    onPeopleChanged = calculatorViewModel::onPeopleInputChanged,
                    onUnitCostChanged = calculatorViewModel::onUnitCostInputChanged,
                    onIncrementItems = calculatorViewModel::incrementItemCount,
                    onDecrementItems = calculatorViewModel::decrementItemCount,
                    onTipToggled = calculatorViewModel::onIncludeTipChanged,
                    onTransportToggled = calculatorViewModel::onIncludeTransportChanged,
                    onPresetSelected = calculatorViewModel::applyPreset,
                    onReset = calculatorViewModel::resetCalculator,
                    onShareBudget = { summary ->
                        shareText(context = context, text = summary)
                    }
                )
            }

            composable(route = DescubreHidalgoScreen.Trivia.name) {
                TriviaScreen(
                    uiState = triviaUiState,
                    onSelectOption = triviaViewModel::selectOption,
                    onNextQuestion = triviaViewModel::nextQuestion,
                    onRestart = triviaViewModel::restartTrivia,
                    onShareScore = { scoreText ->
                        shareText(context = context, text = scoreText)
                    }
                )
            }

            composable(route = DescubreHidalgoScreen.Favoritos.name) {
                FavoritesScreen(
                    uiState = favoritesUiState,
                    onAddFavorite = favoritesViewModel::addFavorite,
                    onToggleVisited = favoritesViewModel::toggleVisited,
                    onDeleteFavorite = favoritesViewModel::deleteFavorite,
                    onGoToExplorer = {
                        explorerViewModel.selectCategory(null)
                        navController.navigate(DescubreHidalgoScreen.Explorador.name)
                    }
                )
            }

            // Ruta oculta del Easter Egg (sin botón visible en el menú principal)
            composable(route = DescubreHidalgoScreen.Secreto.name) {
                SecretScreen(
                    onBackClick = { navController.navigateUp() }
                )
            }
        }
    }
}

private fun shareText(context: Context, text: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.share_subject))
        putExtra(Intent.EXTRA_TEXT, text)
    }
    val chooser = Intent.createChooser(sendIntent, context.getString(R.string.share_chooser_title))
    context.startActivity(chooser)
}
