package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Villa
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.HidalgoCategory

/**
 * Pantalla principal (Inicio / Categorías) con acceso a Gastronomía, Pueblos Mágicos,
 * Quiz Cultural, Calculadora de Ruta, Mis Favoritos y botón para compartir recomendaciones.
 */
@Composable
fun HomeScreen(
    favoritesCount: Int,
    onOpenGastronomy: () -> Unit,
    onOpenMagicTowns: () -> Unit,
    onOpenNaturalAttractions: () -> Unit,
    onOpenCalculator: () -> Unit,
    onOpenTrivia: () -> Unit,
    onOpenFavorites: () -> Unit,
    onShareRecommendations: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                HidalgoHeroBanner(
                    onExploreAll = onOpenGastronomy,
                    onShareClick = onShareRecommendations
                )
            }

            item {
                Text(
                    text = "Explora por categoría",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            item {
                CategoryMenuCard(
                    title = "Gastronomía Típica",
                    subtitle = "Pastes mineros, barbacoa de Actopan, zacahuil, ximbó y escamoles.",
                    icon = Icons.Filled.Restaurant,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    testTag = "card_gastronomia",
                    onClick = onOpenGastronomy
                )
            }

            item {
                CategoryMenuCard(
                    title = "Pueblos Mágicos",
                    subtitle = "Los 9 Pueblos Mágicos: Real del Monte, Huasca, Huichapan, Metztitlán y más.",
                    icon = Icons.Filled.Villa,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    testTag = "card_pueblos_magicos",
                    onClick = onOpenMagicTowns
                )
            }

            item {
                CategoryMenuCard(
                    title = "Atractivos Naturales",
                    subtitle = "Prismas Basálticos, Tolantongo, Peña del Aire, Tula y el Acueducto.",
                    icon = Icons.Filled.Landscape,
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                    testTag = "card_atractivos",
                    onClick = onOpenNaturalAttractions
                )
            }

            item {
                Text(
                    text = "Herramientas de viaje",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            item {
                CategoryMenuCard(
                    title = "Calculadora de Ruta y Pedido",
                    subtitle = "Calcula platillos, entradas, propina, transporte y gasto por persona.",
                    icon = Icons.Filled.Calculate,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    testTag = "card_calculadora",
                    onClick = onOpenCalculator
                )
            }

            item {
                CategoryMenuCard(
                    title = "Quiz Cultural: ¿Cuánto sabes?",
                    subtitle = "Pon a prueba tus conocimientos de historia, sabor y paisajes de Hidalgo.",
                    icon = Icons.Filled.Quiz,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    testTag = "card_trivia",
                    onClick = onOpenTrivia
                )
            }

            item {
                CategoryMenuCard(
                    title = "Mis Favoritos y Por Visitar",
                    subtitle = "Guarda tus platillos y lugares favoritos para marcar los que ya visitaste.",
                    icon = Icons.Filled.Favorite,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    badgeCount = favoritesCount,
                    testTag = "card_favoritos",
                    onClick = onOpenFavorites
                )
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun HidalgoHeroBanner(
    onExploreAll: () -> Unit,
    onShareClick: () -> Unit
) {
    val startColor = MaterialTheme.colorScheme.primaryContainer
    val endColor = MaterialTheme.colorScheme.tertiaryContainer
    val onBannerColor = MaterialTheme.colorScheme.onPrimaryContainer
    val accentCircle = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)

    Card(
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(startColor, endColor)
                    )
                )
                .drawBehind {
                    drawCircle(
                        color = accentCircle,
                        radius = size.minDimension * 0.45f,
                        center = Offset(size.width * 0.9f, size.height * 0.15f)
                    )
                    drawCircle(
                        color = accentCircle,
                        radius = size.minDimension * 0.25f,
                        center = Offset(size.width * 0.12f, size.height * 0.92f)
                    )
                }
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = "GUÍA CULTURAL Y GASTRONÓMICA",
                        style = MaterialTheme.typography.labelSmall,
                        color = onBannerColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                Text(
                    text = "Sabores de montaña, historia minera y aguas termales",
                    style = MaterialTheme.typography.headlineSmall,
                    color = onBannerColor
                )

                Text(
                    text = "Planea tu recorrido por Hidalgo: descubre platillos tradicionales, explora Pueblos Mágicos y guarda tus favoritos.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = onBannerColor.copy(alpha = 0.88f)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(top = 6.dp)
                ) {
                    Button(
                        onClick = onExploreAll,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("hero_explore_button")
                    ) {
                        Text(text = "Comenzar ruta", fontWeight = FontWeight.SemiBold)
                    }

                    OutlinedButton(
                        onClick = onShareClick,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = onBannerColor
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, onBannerColor.copy(alpha = 0.6f)),
                        modifier = Modifier.testTag("hero_share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Compartir")
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryMenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    testTag: String,
    badgeCount: Int? = null,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = containerColor,
                modifier = Modifier.size(56.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = contentColor,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (badgeCount != null && badgeCount > 0) {
                        Badge(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ) {
                            Text(text = badgeCount.toString())
                        }
                    }
                }
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Ir a $title",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
