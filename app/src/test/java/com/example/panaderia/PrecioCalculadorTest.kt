package com.example.panaderia

import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para cálculos de precio y descuentos
 * Valida lógica de negocio para el cálculo de totales
 */
class PrecioCalculadorTest {

    @Test
    fun calcularPrecioConDescuento_10Porciento_aplicaDescuentoCorrectamente() {
        // Given
        val precioOriginal = 100.0
        val porcentajeDescuento = 10.0

        // When
        val precioConDescuento = precioOriginal - (precioOriginal * porcentajeDescuento / 100)

        // Then
        assertEquals(90.0, precioConDescuento, 0.01)
    }

    @Test
    fun calcularPrecioConDescuento_50Porciento_aplicaDescuentoCorrectamente() {
        // Given
        val precioOriginal = 80.0
        val porcentajeDescuento = 50.0

        // When
        val precioConDescuento = precioOriginal - (precioOriginal * porcentajeDescuento / 100)

        // Then
        assertEquals(40.0, precioConDescuento, 0.01)
    }

    @Test
    fun calcularSubtotal_variasUnidades_multiplicaCorrectamente() {
        // Given
        val precioUnitario = 2.5
        val cantidad = 4

        // When
        val subtotal = precioUnitario * cantidad

        // Then
        assertEquals(10.0, subtotal, 0.01)
    }

    @Test
    fun calcularImpuesto_19Porciento_aplicaImpuestoCorrectamente() {
        // Given
        val subtotal = 100.0
        val porcentajeImpuesto = 19.0

        // When
        val impuesto = subtotal * porcentajeImpuesto / 100

        // Then
        assertEquals(19.0, impuesto, 0.01)
    }

    @Test
    fun calcularTotal_conSubtotalEImpuesto_sumaTodoCorrectamente() {
        // Given
        val subtotal = 100.0
        val impuesto = 19.0

        // When
        val total = subtotal + impuesto

        // Then
        assertEquals(119.0, total, 0.01)
    }

    @Test
    fun calcularDescuentoPorCantidad_masDeSeisUnidades_aplicaDescuento() {
        // Given
        val cantidad = 7
        val precioUnitario = 10.0
        val descuentoPorCantidad = 0.15 // 15%

        // When
        val tieneDescuento = cantidad >= 6
        val precioConDescuento = if (tieneDescuento) {
            precioUnitario * (1 - descuentoPorCantidad)
        } else {
            precioUnitario
        }

        // Then
        assertTrue(tieneDescuento)
        assertEquals(8.5, precioConDescuento, 0.01)
    }

    @Test
    fun calcularDescuentoPorCantidad_menosDeSeisUnidades_noAplicaDescuento() {
        // Given
        val cantidad = 5
        val precioUnitario = 10.0
        val descuentoPorCantidad = 0.15

        // When
        val tieneDescuento = cantidad >= 6
        val precioConDescuento = if (tieneDescuento) {
            precioUnitario * (1 - descuentoPorCantidad)
        } else {
            precioUnitario
        }

        // Then
        assertFalse(tieneDescuento)
        assertEquals(10.0, precioConDescuento, 0.01)
    }

    @Test
    fun formatearPrecio_conDosDecimales_muestraFormatoMoneda() {
        // Given
        val precio = 1234.5

        // When
        val precioFormateado = String.format("$%.2f", precio)

        // Then
        assertEquals("$1234.50", precioFormateado)
    }

    @Test
    fun redondearPrecio_aDosDecimales_redondeaCorrectamente() {
        // Given
        val precio = 12.346

        // When
        val precioRedondeado = Math.round(precio * 100.0) / 100.0

        // Then
        assertEquals(12.35, precioRedondeado, 0.01)
    }

    @Test
    fun calcularPrecioMayorista_conDescuentoEspecial_aplicaDescuentoMayorista() {
        // Given
        val precioMinorista = 100.0
        val descuentoMayorista = 0.25 // 25%

        // When
        val precioMayorista = precioMinorista * (1 - descuentoMayorista)

        // Then
        assertEquals(75.0, precioMayorista, 0.01)
    }
}

