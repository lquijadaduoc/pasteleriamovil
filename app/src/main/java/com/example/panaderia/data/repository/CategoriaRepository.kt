package com.example.panaderia.data.repository

import com.example.panaderia.data.model.Categoria
import com.example.panaderia.data.model.CategoriaType

class CategoriaRepository {

    // Mapeo de IDs locales a nombres de categoría de la API
    private fun mapCategoriaIdToApiName(id: String): String {
        return when (id) {
            "TC", "TT", "TE" -> "tortas"
            "PT", "PI" -> "pasteles"
            "PG" -> "galletas"
            "PSA", "PV" -> "postres"
            else -> id.lowercase()
        }
    }

    fun obtenerTodasLasCategorias(): List<Categoria> {
        return listOf(
            Categoria(
                id = "tortas",
                nombre = "Tortas",
                descripcion = "Deliciosas tortas de diversos tamaños y formas, perfectas para celebraciones",
                icono = "🎂"
            ),
            Categoria(
                id = "pasteles",
                nombre = "Pasteles",
                descripcion = "Pasteles tradicionales con diversos sabores y decoraciones",
                icono = "🍰"
            ),
            Categoria(
                id = "galletas",
                nombre = "Galletas",
                descripcion = "Galletas artesanales con ingredientes de primera calidad",
                icono = "🍪"
            ),
            Categoria(
                id = "postres",
                nombre = "Postres",
                descripcion = "Postres variados para endulzar cualquier momento",
                icono = "🧁"
            )
        )
    }

    fun obtenerCategoriaPorId(id: String): Categoria? {
        return obtenerTodasLasCategorias().find { it.id == id }
    }

    fun getApiCategoryName(id: String): String {
        return mapCategoriaIdToApiName(id)
    }
}
