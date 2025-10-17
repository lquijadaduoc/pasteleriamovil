package com.example.panaderia.data.repository

import com.example.panaderia.data.model.Categoria
import com.example.panaderia.data.model.CategoriaType

class CategoriaRepository {

    fun obtenerTodasLasCategorias(): List<Categoria> {
        return listOf(
            Categoria(
                id = "TC",
                nombre = "Tortas Cuadradas",
                descripcion = "Deliciosas tortas de forma cuadrada, perfectas para celebraciones y eventos especiales",
                icono = "🎂"
            ),
            Categoria(
                id = "TT",
                nombre = "Tortas Circulares",
                descripcion = "Tortas tradicionales circulares con diversos sabores y decoraciones",
                icono = "🍰"
            ),
            Categoria(
                id = "PI",
                nombre = "Postres Individuales",
                descripcion = "Postres en porciones individuales, ideales para degustar en cualquier momento",
                icono = "🧁"
            ),
            Categoria(
                id = "PSA",
                nombre = "Productos Sin Azúcar",
                descripcion = "Opciones saludables sin azúcar añadida, sin sacrificar el sabor",
                icono = "🍃"
            ),
            Categoria(
                id = "PT",
                nombre = "Pastelería Tradicional",
                descripcion = "Recetas tradicionales que han pasado de generación en generación",
                icono = "🥐"
            ),
            Categoria(
                id = "PG",
                nombre = "Productos Sin Gluten",
                descripcion = "Deliciosas opciones sin gluten para todos los gustos",
                icono = "🌾"
            ),
            Categoria(
                id = "PV",
                nombre = "Productos Vegana",
                descripcion = "Productos 100% veganos, sin ingredientes de origen animal",
                icono = "🌱"
            ),
            Categoria(
                id = "TE",
                nombre = "Tortas Especiales",
                descripcion = "Tortas diseñadas para ocasiones especiales y celebraciones únicas",
                icono = "🎉"
            )
        )
    }

    fun obtenerCategoriaPorId(id: String): Categoria? {
        return obtenerTodasLasCategorias().find { it.id == id }
    }
}

