package com.example.panaderia.data.repository

import com.example.panaderia.data.model.FormaProducto
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.model.Tamano
import com.example.panaderia.data.model.TipoProducto

class ProductoRepository {

    fun obtenerProductosDestacados(): List<Producto> {
        return listOf(
            Producto(
                id = 1,
                nombre = "Torta Mil Hojas Clásica",
                descripcion = "Nuestra receta tradicional con más de 50 años de historia. Capas de masa hojaldrada con manjar y crema.",
                precio = 18500.0,
                imagenUrl = "🎂",
                tipo = TipoProducto.TORTA,
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 2,
                nombre = "Torta Selva Negra",
                descripcion = "Bizcocho de chocolate con cerezas y crema chantilly. Un clásico alemán con nuestro toque especial.",
                precio = 22000.0,
                imagenUrl = "🍰",
                tipo = TipoProducto.TORTA,
                tamano = Tamano.GRANDE,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 3,
                nombre = "Torta Tres Leches",
                descripcion = "Esponjoso bizcocho bañado en tres tipos de leche. Ideal para celebraciones.",
                precio = 16000.0,
                imagenUrl = "🧁",
                tipo = TipoProducto.TORTA,
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CUADRADA
            ),
            Producto(
                id = 4,
                nombre = "Pastel de Chocolate Premium",
                descripcion = "Elaborado con chocolate belga importado. Un placer para los amantes del cacao.",
                precio = 25000.0,
                imagenUrl = "🍫",
                tipo = TipoProducto.PASTEL,
                tamano = Tamano.GRANDE,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 5,
                nombre = "Torta Frutal Especial",
                descripcion = "Torta decorada con frutas frescas de temporada. Ligera y refrescante.",
                precio = 19500.0,
                imagenUrl = "🍓",
                tipo = TipoProducto.TORTA,
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 6,
                nombre = "Cheesecake de Frambuesa",
                descripcion = "Base de galleta con relleno cremoso de queso y coulis de frambuesa.",
                precio = 21000.0,
                imagenUrl = "🍰",
                tipo = TipoProducto.PASTEL,
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            )
        )
    }
}

