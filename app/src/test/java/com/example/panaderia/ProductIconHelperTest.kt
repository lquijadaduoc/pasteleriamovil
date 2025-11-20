package com.example.panaderia

import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.model.TipoProducto
import com.example.panaderia.utils.ProductIconHelper
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para ProductIconHelper
 * Valida la asignación correcta de iconos a productos
 */
class ProductIconHelperTest {

    @Test
    fun getIconForProduct_pan_retornaIconoCorrecto() {
        // Given
        val producto = "Pan Integral"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🥖", icono)
    }

    @Test
    fun getIconForProduct_pastel_retornaIconoCorrecto() {
        // Given
        val producto = "Pastel de Chocolate"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        // El icono de chocolate es prioritario sobre el de pastel
        assertEquals("🍫", icono)
    }

    @Test
    fun getIconForProduct_croissant_retornaIconoCorrecto() {
        // Given
        val producto = "Croissant"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🥐", icono)
    }

    @Test
    fun getIconForProduct_galleta_retornaIconoCorrecto() {
        // Given
        val producto = "Galletas de Avena"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🍪", icono)
    }

    @Test
    fun getIconForProduct_donut_retornaIconoCorrecto() {
        // Given
        val producto = "Donut Glaseado"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🍩", icono)
    }

    @Test
    fun getIconForProduct_productoDesconocido_retornaIconoDefault() {
        // Given
        val producto = "Producto Desconocido"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertNotNull(icono)
        assertFalse(icono.isEmpty())
    }
}

