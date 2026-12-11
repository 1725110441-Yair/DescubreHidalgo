package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ui.viewmodel.BudgetCalculatorUiState
import java.text.NumberFormat
import java.util.Locale

private data class BudgetPreset(val label: String, val cost: Double)

private val hidalgoPresets = listOf(
    BudgetPreset("Paste ($32)", 32.0),
    BudgetPreset("Tlacoyos ($45)", 45.0),
    BudgetPreset("Tula / Museo ($95)", 95.0),
    BudgetPreset("Prismas ($100)", 100.0),
    BudgetPreset("Ximbó ($150)", 150.0),
    BudgetPreset("Barbacoa ($180)", 180.0),
    BudgetPreset("Tolantongo ($230)", 230.0)
)

/**
 * Calculadora de Presupuesto / Pedido (estilo Tip Calculator + Dessert Clicker).
 */
@Composable
fun BudgetCalculatorScreen(
    uiState: BudgetCalculatorUiState,
    onPeopleChanged: (String) -> Unit,
    onUnitCostChanged: (String) -> Unit,
    onIncrementItems: () -> Unit,
    onDecrementItems: () -> Unit,
    onTipToggled: (Boolean) -> Unit,
    onTransportToggled: (Boolean) -> Unit,
    onPresetSelected: (String, Double) -> Unit,
    onReset: () -> Unit,
    onShareBudget: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val currency = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Precios rápidos de referencia",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(hidalgoPresets) { preset ->
                            FilterChip(
                                selected = uiState.selectedPresetLabel == preset.label,
                                onClick = { onPresetSelected(preset.label, preset.cost) },
                                label = { Text(preset.label) },
                                modifier = Modifier.testTag("preset_${preset.label}")
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "Datos del pedido o recorrido",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        OutlinedTextField(
                            value = uiState.peopleInput,
                            onValueChange = onPeopleChanged,
                            label = { Text("Número de personas") },
                            leadingIcon = {
                                Icon(Icons.Filled.Group, contentDescription = null)
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_people")
                        )

                        OutlinedTextField(
                            value = uiState.unitCostInput,
                            onValueChange = onUnitCostChanged,
                            label = { Text("Costo por platillo o entrada (MXN)") },
                            leadingIcon = {
                                Icon(Icons.Filled.AttachMoney, contentDescription = null)
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_unit_cost")
                        )

                        HorizontalDivider()

                        // Contador estilo Dessert Clicker
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.RestaurantMenu,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Column {
                                    Text(
                                        text = "Platillos / Entradas",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = "Toca + o - para ajustar cantidad",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                FilledTonalIconButton(
                                    onClick = onDecrementItems,
                                    modifier = Modifier.testTag("decrement_items_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Remove,
                                        contentDescription = "Disminuir platillos"
                                    )
                                }
                                Text(
                                    text = uiState.itemCount.toString(),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.testTag("item_count_text")
                                )
                                FilledTonalIconButton(
                                    onClick = onIncrementItems,
                                    modifier = Modifier.testTag("increment_items_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Add,
                                        contentDescription = "Aumentar platillos"
                                    )
                                }
                            }
                        }

                        HorizontalDivider()

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Incluir propina (15%)",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "Sobre el consumo de alimentos",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = uiState.includeTip,
                                onCheckedChange = onTipToggled,
                                modifier = Modifier.testTag("switch_tip")
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DirectionsCar,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary
                                )
                                Column {
                                    Text(
                                        text = "Incluir transporte (+$220 MXN)",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = "Gasolina / casetas estimadas en ruta",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = uiState.includeTransport,
                                onCheckedChange = onTransportToggled,
                                modifier = Modifier.testTag("switch_transport")
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Resumen en tiempo real",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        SummaryLine("Subtotal (${uiState.itemCount} x ${currency.format(uiState.unitCost)})", currency.format(uiState.subtotal))
                        SummaryLine("Propina (15%)", currency.format(uiState.tipAmount))
                        SummaryLine("Transporte / casetas", currency.format(uiState.transportAmount))
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.25f),
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                        SummaryLine(
                            label = "Total estimado",
                            value = currency.format(uiState.totalAmount),
                            highlight = true
                        )
                        SummaryLine(
                            label = "Por persona (${uiState.peopleCount})",
                            value = currency.format(uiState.perPersonAmount),
                            highlight = true
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onReset,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("reset_calculator_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Reiniciar")
                    }

                    Button(
                        onClick = {
                            val summary = buildString {
                                append("Presupuesto de viaje por Hidalgo:\n")
                                append("• ${uiState.itemCount} platillos/entradas de ${currency.format(uiState.unitCost)}\n")
                                append("• Total estimado: ${currency.format(uiState.totalAmount)} MXN\n")
                                append("• Para ${uiState.peopleCount} personas: ${currency.format(uiState.perPersonAmount)} MXN c/u")
                            }
                            onShareBudget(summary)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("share_budget_button")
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
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun SummaryLine(
    label: String,
    value: String,
    highlight: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = if (highlight) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Text(
            text = value,
            style = if (highlight) MaterialTheme.typography.titleLarge else MaterialTheme.typography.bodyLarge,
            fontWeight = if (highlight) FontWeight.Bold else FontWeight.Medium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
