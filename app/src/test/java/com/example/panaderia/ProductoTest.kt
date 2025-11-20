package com.example.panaderia

import com.example.panaderia.data.model.Producto
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para el modelo Producto
 * Valida la creación y propiedades de los productos
 */
class ProductoTest {

    @Test
    fun crearProducto_conDatosValidos_retornaProductoCompleto() {
        // Given
        val id = 1
        val nombre = "Pan Integral"
        val descripcion = "Pan saludable"
        val precio = 2.50

        // When
        val producto = Producto(
            id = id,
            nombre = nombre,
            descripcion = descripcion,
            precio = precio
        )

        // Then
        assertEquals(id, producto.id)
        assertEquals(nombre, producto.nombre)
        assertEquals(descripcion, producto.descripcion)
    }

    @Test
    fun crearProducto_conImagenUrl_retornaImagenCorrecta() {
        // Given
        val imagenUrl = "🥐"
        val producto = Producto(
            id = 1,
            nombre = "Croissant",
            precio = 1.50,
            imagenUrl = imagenUrl
        )

        // When
        val imagen = producto.imagenUrl

        // Then
        assertEquals(imagenUrl, imagen)
    }

    @Test
    fun productoConPrecio_calculoConDescuento_retornaPrecioCorrecto() {
        // Given
        val precioOriginal = 10.0
        val descuento = 0.20 // 20%
        val producto = Producto(
            id = 1,
            nombre = "Pastel",
            precio = precioOriginal
        )

        // When
        val precio = producto.precio ?: 0.0
        val precioConDescuento = precio * (1 - descuento)

        // Then
        assertEquals(8.0, precioConDescuento, 0.01)
    }

    @Test
    fun productoConNombre_tieneNombreAsignado() {
        // Given & When
        val producto = Producto(
            id = 1,
            nombre = "Pastel de Chocolate",
            precio = 15.0
        )

        // Then
        assertNotNull(producto.nombre)
        assertEquals("Pastel de Chocolate", producto.nombre)
    }
}

