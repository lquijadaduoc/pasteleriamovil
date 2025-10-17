package com.example.panaderia.data.repository

import com.example.panaderia.data.model.FormaProducto
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.model.Tamano
import com.example.panaderia.data.model.TipoProducto

class ProductoRepository {

    fun obtenerTodosLosProductos(): List<Producto> {
        return listOf(
            // Tortas Cuadradas
            Producto(
                id = 1,
                codigo = "TC001",
                nombre = "Torta Cuadrada de Chocolate",
                descripcion = "Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales.",
                precio = 45000.0,
                imagenUrl = "🍫",
                tipo = TipoProducto.TORTA,
                categoria = "TC",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CUADRADA
            ),
            Producto(
                id = 2,
                codigo = "TC002",
                nombre = "Torta Cuadrada de Frutas",
                descripcion = "Una mezcla de frutas frescas y crema chantilly sobre un suave bizcocho de vainilla, ideal para celebraciones.",
                precio = 50000.0,
                imagenUrl = "🍓",
                tipo = TipoProducto.TORTA,
                categoria = "TC",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CUADRADA
            ),

            // Tortas Circulares
            Producto(
                id = 3,
                codigo = "TT001",
                nombre = "Torta Circular de Vainilla",
                descripcion = "Bizcocho de vainilla clásico relleno con crema pastelera y cubierto con un glaseado dulce, perfecto para cualquier ocasión.",
                precio = 40000.0,
                imagenUrl = "🎂",
                tipo = TipoProducto.TORTA,
                categoria = "TT",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 4,
                codigo = "TT002",
                nombre = "Torta Circular de Manjar",
                descripcion = "Torta tradicional chilena con manjar y nueces, un deleite para los amantes de los sabores dulces y clásicos.",
                precio = 42000.0,
                imagenUrl = "🍰",
                tipo = TipoProducto.TORTA,
                categoria = "TT",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            ),

            // Postres Individuales
            Producto(
                id = 5,
                codigo = "PI001",
                nombre = "Mousse de Chocolate",
                descripcion = "Postre individual cremoso y suave, hecho con chocolate de alta calidad, ideal para los amantes del chocolate.",
                precio = 5000.0,
                imagenUrl = "🍫",
                tipo = TipoProducto.POSTRE,
                categoria = "PI",
                tamano = Tamano.PEQUENO,
                permitePersonalizacion = false
            ),
            Producto(
                id = 6,
                codigo = "PI002",
                nombre = "Tiramisú Clásico",
                descripcion = "Un postre italiano individual con capas de café, mascarpone y cacao, perfecto para finalizar cualquier comida.",
                precio = 5500.0,
                imagenUrl = "☕",
                tipo = TipoProducto.POSTRE,
                categoria = "PI",
                tamano = Tamano.PEQUENO,
                permitePersonalizacion = false
            ),

            // Productos Sin Azúcar
            Producto(
                id = 7,
                codigo = "PSA001",
                nombre = "Torta Sin Azúcar de Naranja",
                descripcion = "Torta ligera y deliciosa, endulzada naturalmente, ideal para quienes buscan opciones más saludables.",
                precio = 48000.0,
                imagenUrl = "🍊",
                tipo = TipoProducto.TORTA,
                categoria = "PSA",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 8,
                codigo = "PSA002",
                nombre = "Cheesecake Sin Azúcar",
                descripcion = "Suave y cremoso, este cheesecake es una opción perfecta para disfrutar sin culpa.",
                precio = 47000.0,
                imagenUrl = "🧀",
                tipo = TipoProducto.PASTEL,
                categoria = "PSA",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            ),

            // Pastelería Tradicional
            Producto(
                id = 9,
                codigo = "PT001",
                nombre = "Empanada de Manzana",
                descripcion = "Pastelería tradicional rellena de manzanas especiadas, perfecta para un dulce desayuno o merienda.",
                precio = 3000.0,
                imagenUrl = "🥐",
                tipo = TipoProducto.PASTEL,
                categoria = "PT",
                tamano = Tamano.PEQUENO,
                permitePersonalizacion = false
            ),
            Producto(
                id = 10,
                codigo = "PT002",
                nombre = "Tarta de Santiago",
                descripcion = "Tradicional tarta española hecha con almendras, azúcar, y huevos, una delicia para los amantes de los postres clásicos.",
                precio = 6000.0,
                imagenUrl = "🥧",
                tipo = TipoProducto.PASTEL,
                categoria = "PT",
                tamano = Tamano.PEQUENO,
                permitePersonalizacion = false
            ),

            // Productos Sin Gluten
            Producto(
                id = 11,
                codigo = "PG001",
                nombre = "Brownie Sin Gluten",
                descripcion = "Rico y denso, este brownie es perfecto para quienes necesitan evitar el gluten sin sacrificar el sabor.",
                precio = 4000.0,
                imagenUrl = "🍫",
                tipo = TipoProducto.PASTEL,
                categoria = "PG",
                tamano = Tamano.PEQUENO,
                permitePersonalizacion = false
            ),
            Producto(
                id = 12,
                codigo = "PG002",
                nombre = "Pan Sin Gluten",
                descripcion = "Suave y esponjoso, ideal para sándwiches o para acompañar cualquier comida.",
                precio = 3500.0,
                imagenUrl = "🍞",
                tipo = TipoProducto.PASTEL,
                categoria = "PG",
                tamano = Tamano.PEQUENO,
                permitePersonalizacion = false
            ),

            // Productos Vegana
            Producto(
                id = 13,
                codigo = "PV001",
                nombre = "Torta Vegana de Chocolate",
                descripcion = "Torta de chocolate húmeda y deliciosa, hecha sin productos de origen animal, perfecta para veganos.",
                precio = 50000.0,
                imagenUrl = "🌱",
                tipo = TipoProducto.TORTA,
                categoria = "PV",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 14,
                codigo = "PV002",
                nombre = "Galletas Veganas de Avena",
                descripcion = "Crujientes y sabrosas, estas galletas son una excelente opción para un snack saludable y vegano.",
                precio = 4500.0,
                imagenUrl = "🍪",
                tipo = TipoProducto.GALLETA,
                categoria = "PV",
                tamano = Tamano.PEQUENO,
                permitePersonalizacion = false
            ),

            // Tortas Especiales
            Producto(
                id = 15,
                codigo = "TE001",
                nombre = "Torta Especial de Cumpleaños",
                descripcion = "Diseñada especialmente para celebraciones, personalizable con decoraciones y mensajes únicos.",
                precio = 55000.0,
                imagenUrl = "🎉",
                tipo = TipoProducto.TORTA,
                categoria = "TE",
                tamano = Tamano.GRANDE,
                forma = FormaProducto.CIRCULAR
            ),
            Producto(
                id = 16,
                codigo = "TE002",
                nombre = "Torta Especial de Boda",
                descripcion = "Elegante y deliciosa, esta torta está diseñada para ser el centro de atención en cualquier boda.",
                precio = 60000.0,
                imagenUrl = "💒",
                tipo = TipoProducto.TORTA,
                categoria = "TE",
                tamano = Tamano.GRANDE,
                forma = FormaProducto.CIRCULAR
            )
        )
    }

    fun obtenerProductosDestacados(): List<Producto> {
        return obtenerTodosLosProductos().take(6)
    }

    fun obtenerProductosPorCategoria(categoriaId: String): List<Producto> {
        return obtenerTodosLosProductos().filter { it.categoria == categoriaId }
    }

    fun obtenerProductoPorId(id: Int): Producto? {
        return obtenerTodosLosProductos().find { it.id == id }
    }

    fun obtenerProductoPorCodigo(codigo: String): Producto? {
        return obtenerTodosLosProductos().find { it.codigo == codigo }
    }
}
