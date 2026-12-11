package com.example.data.model

/**
 * Categorías principales de experiencias en Hidalgo.
 */
enum class HidalgoCategory(val label: String) {
    GASTRONOMIA("Gastronomía"),
    PUEBLOS_MAGICOS("Pueblos Mágicos"),
    ATRACTIVOS("Atractivos Naturales")
}

/**
 * Claves de íconos vectoriales de Material para representar cada elemento del catálogo.
 */
enum class HidalgoIconKey {
    PASTE,
    BARBACOA,
    ZACAHUIL,
    XIMBO,
    ESCAMOLES,
    BEBIDA,
    PLATILLO,
    PUEBLO_MINERO,
    BOSQUE,
    PRISMAS,
    GRUTAS,
    GEISER,
    ARQUEOLOGIA,
    MONUMENTO,
    MIRADOR,
    ACUEDUCTO
}

/**
 * Modelo inmutable de un platillo típico, Pueblo Mágico o atractivo natural de Hidalgo.
 */
data class HidalgoItem(
    val id: String,
    val name: String,
    val category: HidalgoCategory,
    val region: String,
    val shortDescription: String,
    val detailInfo: String,
    val estimatedPrice: Double,
    val priceNote: String,
    val iconKey: HidalgoIconKey,
    val travelTip: String = ""
)
