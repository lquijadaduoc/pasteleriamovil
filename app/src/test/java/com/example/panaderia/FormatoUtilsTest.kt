package com.example.panaderia

import org.junit.Test
import org.junit.Assert.*
import java.text.NumberFormat
import java.util.Locale

/**
 * Pruebas unitarias para utilidades de formato
 * Valida el formateo de precios y textos
 */
class FormatoUtilsTest {

    @Test
    fun formatearPrecio_conDecimales_retornaFormatoChileno() {
        // Given
        val precio = 1500.50
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

        // When
        val precioFormateado = formato.format(precio)

        // Then
        assertTrue(precioFormateado.contains("1"))
        assertTrue(precioFormateado.contains("500"))
    }

    @Test
    fun formatearPrecio_sinDecimales_retornaEntero() {
        // Given
        val precio = 2000.0

        // When
        val precioFormateado = if (precio % 1 == 0.0) {
            precio.toInt().toString()
        } else {
            precio.toString()
        }

        // Then
        assertEquals("2000", precioFormateado)
    }

    @Test
    fun formatearTelefono_agregarEspacios() {
        // Given
        val telefono = "912345678"

        // When
        val telefonoFormateado = telefono.chunked(3).joinToString(" ")

        // Then
        assertTrue(telefonoFormateado.contains(" "))
        assertEquals("912 345 678", telefonoFormateado)
    }

    @Test
    fun capitalizarTexto_primeraLetraMayuscula() {
        // Given
        val texto = "hola mundo"

        // When
        val textoCapitalizado = texto.replaceFirstChar { it.uppercase() }

        // Then
        assertEquals("Hola mundo", textoCapitalizado)
    }

    @Test
    fun calcularDescuento_porcentaje_retornaPrecioFinal() {
        // Given
        val precioOriginal = 100.0
        val descuentoPorcentaje = 15.0

        // When
        val descuento = precioOriginal * (descuentoPorcentaje / 100)
        val precioFinal = precioOriginal - descuento

        // Then
        assertEquals(15.0, descuento, 0.01)
        assertEquals(85.0, precioFinal, 0.01)
    }

    @Test
    fun validarRangoNumerico_dentroDelRango() {
        // Given
        val valor = 50
        val min = 1
        val max = 100

        // When
        val estaDentroDelRango = valor in min..max

        // Then
        assertTrue(estaDentroDelRango)
    }

    @Test
    fun validarRangoNumerico_fueraDelRango() {
        // Given
        val valor = 150
        val min = 1
        val max = 100

        // When
        val estaDentroDelRango = valor in min..max

        // Then
        assertFalse(estaDentroDelRango)
    }

    @Test
    fun redondearPrecio_dosDecimales() {
        // Given
        val precio = 10.5555

        // When
        val precioRedondeado = String.format("%.2f", precio).toDouble()

        // Then
        assertEquals(10.56, precioRedondeado, 0.001)
    }

    @Test
    fun truncarTexto_longitudMaxima() {
        // Given
        val texto = "Este es un texto muy largo que necesita ser truncado"
        val maxLength = 20

        // When
        val textoTruncado = if (texto.length > maxLength) {
            texto.substring(0, maxLength) + "..."
        } else {
            texto
        }

        // Then
        assertTrue(textoTruncado.length <= maxLength + 3)
        assertTrue(textoTruncado.endsWith("..."))
    }
}

