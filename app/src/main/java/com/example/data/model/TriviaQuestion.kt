package com.example.data.model

/**
 * Modelo inmutable para cada pregunta de la trivia cultural de Hidalgo.
 */
data class TriviaQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)
