package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.datasource.HidalgoDataSource
import com.example.data.model.TriviaQuestion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado inmutable de la Trivia Cultural "¿Cuánto sabes de Hidalgo?" (estilo Unscramble).
 */
data class TriviaUiState(
    val questions: List<TriviaQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerRevealed: Boolean = false,
    val score: Int = 0,
    val correctCount: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val isGameFinished: Boolean = false
) {
    val currentQuestion: TriviaQuestion?
        get() = questions.getOrNull(currentQuestionIndex)

    val totalQuestions: Int
        get() = questions.size
}

class TriviaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(createInitialState())
    val uiState: StateFlow<TriviaUiState> = _uiState.asStateFlow()

    private fun createInitialState(): TriviaUiState {
        val randomized = HidalgoDataSource.triviaQuestions.shuffled().take(10)
        return TriviaUiState(questions = randomized)
    }

    fun selectOption(optionIndex: Int) {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.isAnswerRevealed) return

        val isCorrect = optionIndex == question.correctAnswerIndex
        val newStreak = if (isCorrect) state.currentStreak + 1 else 0
        val pointsEarned = if (isCorrect) 10 + (newStreak - 1) * 5 else 0

        _uiState.update {
            it.copy(
                selectedOptionIndex = optionIndex,
                isAnswerRevealed = true,
                score = it.score + pointsEarned,
                correctCount = if (isCorrect) it.correctCount + 1 else it.correctCount,
                currentStreak = newStreak,
                bestStreak = maxOf(it.bestStreak, newStreak)
            )
        }
    }

    fun nextQuestion() {
        val state = _uiState.value
        if (state.currentQuestionIndex + 1 >= state.questions.size) {
            _uiState.update { it.copy(isGameFinished = true) }
        } else {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = it.currentQuestionIndex + 1,
                    selectedOptionIndex = null,
                    isAnswerRevealed = false
                )
            }
        }
    }

    fun restartTrivia() {
        _uiState.value = createInitialState()
    }
}
