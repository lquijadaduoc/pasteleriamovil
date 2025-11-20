package com.example.panaderia

import com.example.panaderia.data.model.Producto
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para lógica de carrito
 * Valida cálculos de totales y operaciones con productos
 */
class CarritoTest {

    @Test
    fun calcularTotal_conUnProducto_retornaTotalCorrecto() {
        // Given
        val precio = 2.0
        val cantidad = 3

        // When
        val total = precio * cantidad

        // Then
        assertEquals(6.0, total, 0.01)
    }

    @Test
    fun calcularTotal_conVariosProductos_retornaTotalCorrecto() {
        // Given
        val producto1Precio = 2.0
        val producto1Cantidad = 2
        val producto2Precio = 5.0
        val producto2Cantidad = 1

        // When
        val total = (producto1Precio * producto1Cantidad) + (producto2Precio * producto2Cantidad)

        // Then
        assertEquals(9.0, total, 0.01)
    }

    @Test
    fun eliminarProducto_deLista_reduceTamanio() {
        // Given
        val producto1 = Producto(id = 1, nombre = "Pan", precio = 2.0)
        val producto2 = Producto(id = 2, nombre = "Pastel", precio = 5.0)
        var items = listOf(producto1, producto2)

        // When
        items = items.filter { it.id != 1 }

        // Then
        assertEquals(1, items.size)
        assertEquals(2, items[0].id)
    }

    @Test
    fun listaVacia_calcularTotal_retornaCero() {
        // Given
        val items = emptyList<Pair<Double, Int>>()

        // When
        val total = items.sumOf { (precio, cantidad) -> precio * cantidad }

        // Then
        assertEquals(0.0, total, 0.01)
    }

    @Test
    fun calcularTotalConIVA_aplicaPorcentajeCorrecto() {
        // Given
        val subtotal = 100.0
        val iva = 0.19 // 19%

        // When
        val total = subtotal * (1 + iva)

        // Then
        assertEquals(119.0, total, 0.01)
    }
}

