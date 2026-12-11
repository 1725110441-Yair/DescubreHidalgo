package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado inmutable de la Calculadora de Presupuesto / Pedido (estilo Tip Calculator + Dessert Clicker).
 */
data class BudgetCalculatorUiState(
    val peopleInput: String = "2",
    val unitCostInput: String = "150",
    val itemCount: Int = 2,
    val includeTip: Boolean = true,
    val includeTransport: Boolean = false,
    val selectedPresetLabel: String = "Personalizado"
) {
    val peopleCount: Int
        get() = peopleInput.toIntOrNull()?.coerceAtLeast(1) ?: 1

    val unitCost: Double
        get() = unitCostInput.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0

    val subtotal: Double
        get() = unitCost * itemCount

    val tipAmount: Double
        get() = if (includeTip) subtotal * 0.15 else 0.0

    val transportAmount: Double
        get() = if (includeTransport) 220.0 else 0.0

    val totalAmount: Double
        get() = subtotal + tipAmount + transportAmount

    val perPersonAmount: Double
        get() = totalAmount / peopleCount
}

class BudgetCalculatorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BudgetCalculatorUiState())
    val uiState: StateFlow<BudgetCalculatorUiState> = _uiState.asStateFlow()

    fun onPeopleInputChanged(input: String) {
        val sanitized = input.filter { it.isDigit() }.take(3)
        _uiState.update { it.copy(peopleInput = sanitized) }
    }

    fun onUnitCostInputChanged(input: String) {
        val sanitized = buildString {
            var hasDot = false
            for (ch in input) {
                if (ch.isDigit()) {
                    append(ch)
                } else if (ch == '.' && !hasDot) {
                    hasDot = true
                    append(ch)
                }
            }
        }.take(7)
        _uiState.update {
            it.copy(
                unitCostInput = sanitized,
                selectedPresetLabel = "Personalizado"
            )
        }
    }

    fun incrementItemCount() {
        _uiState.update { it.copy(itemCount = (it.itemCount + 1).coerceAtMost(99)) }
    }

    fun decrementItemCount() {
        _uiState.update { it.copy(itemCount = (it.itemCount - 1).coerceAtLeast(1)) }
    }

    fun onIncludeTipChanged(enabled: Boolean) {
        _uiState.update { it.copy(includeTip = enabled) }
    }

    fun onIncludeTransportChanged(enabled: Boolean) {
        _uiState.update { it.copy(includeTransport = enabled) }
    }

    fun applyPreset(label: String, unitCost: Double) {
        val formattedCost = if (unitCost % 1.0 == 0.0) {
            unitCost.toInt().toString()
        } else {
            unitCost.toString()
        }
        _uiState.update {
            it.copy(
                unitCostInput = formattedCost,
                selectedPresetLabel = label
            )
        }
    }

    fun resetCalculator() {
        _uiState.value = BudgetCalculatorUiState()
    }
}
