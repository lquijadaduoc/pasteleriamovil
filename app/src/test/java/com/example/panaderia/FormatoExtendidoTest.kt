package com.example.panaderia

import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para formato de datos
 * Valida formateo de fechas, moneda y textos
 */
class FormatoExtendidoTest {

    @Test
    fun formatearFecha_formatoCorto_muestraFechaCorta() {
        // Given
        val fecha = "2024-01-15"

        // When
        val partes = fecha.split("-")
        val fechaFormateada = "${partes[2]}/${partes[1]}/${partes[0]}"

        // Then
        assertEquals("15/01/2024", fechaFormateada)
    }

    @Test
    fun formatearFecha_soloMesAnio_muestraFormatoCorto() {
        // Given
        val fecha = "2024-01-15"

        // When
        val partes = fecha.split("-")
        val mesAnio = "${partes[1]}/${partes[0]}"

        // Then
        assertEquals("01/2024", mesAnio)
    }

    @Test
    fun formatearMoneda_conSimbolo_muestraMonedaCLP() {
        // Given
        val monto = 1500.0

        // When
        val montoFormateado = String.format("$%.0f CLP", monto)

        // Then
        assertEquals("$1500 CLP", montoFormateado)
    }

    @Test
    fun formatearMoneda_conSeparadorMiles_muestraSeparador() {
        // Given
        val monto = 15000

        // When
        val montoFormateado = String.format("%,d", monto)

        // Then
        assertTrue(montoFormateado.contains("15"))
    }

    @Test
    fun formatearNombre_aMayusculas_convierteCorrectamente() {
        // Given
        val nombre = "pan integral"

        // When
        val nombreFormateado = nombre.uppercase()

        // Then
        assertEquals("PAN INTEGRAL", nombreFormateado)
    }

    @Test
    fun formatearNombre_capitalizarPalabras_capitalizaCorrectamente() {
        // Given
        val nombre = "pan integral de centeno"

        // When
        val nombreCapitalizado = nombre.split(" ").joinToString(" ") {
            it.replaceFirstChar { char -> char.uppercase() }
        }

        // Then
        assertEquals("Pan Integral De Centeno", nombreCapitalizado)
    }

    @Test
    fun truncarTexto_longitudMaxima_truncaConPuntosSuspensivos() {
        // Given
        val texto = "Este es un texto muy largo que necesita ser truncado"
        val maxLongitud = 20

        // When
        val textoTruncado = if (texto.length > maxLongitud) {
            texto.take(maxLongitud) + "..."
        } else {
            texto
        }

        // Then
        assertTrue(textoTruncado.length <= maxLongitud + 3)
        assertTrue(textoTruncado.endsWith("..."))
    }

    @Test
    fun formatearTelefono_conCodigo_muestraFormatoCompleto() {
        // Given
        val telefono = "987654321"

        // When
        val telefonoFormateado = "+56 9 $telefono"

        // Then
        assertEquals("+56 9 987654321", telefonoFormateado)
    }

    @Test
    fun formatearDireccion_multilinea_concatenaCorrectamente() {
        // Given
        val calle = "Av. Principal"
        val numero = "123"
        val comuna = "Santiago"

        // When
        val direccionCompleta = "$calle $numero, $comuna"

        // Then
        assertEquals("Av. Principal 123, Santiago", direccionCompleta)
    }

    @Test
    fun formatearPorcentaje_conDecimales_muestraFormatoCorrect() {
        // Given
        val porcentaje = 15.5

        // When
        val porcentajeFormateado = String.format("%.1f%%", porcentaje)

        // Then
        assertEquals("15.5%", porcentajeFormateado)
    }

    @Test
    fun formatearCantidad_conUnidades_agregaTextoUnidad() {
        // Given
        val cantidad = 5
        val unidad = "unidades"

        // When
        val textoFormateado = "$cantidad $unidad"

        // Then
        assertEquals("5 unidades", textoFormateado)
    }

    @Test
    fun formatearTiempo_minutosAHoras_conviereCorrectamente() {
        // Given
        val minutos = 90

        // When
        val horas = minutos / 60
        val minutosRestantes = minutos % 60
        val tiempoFormateado = "${horas}h ${minutosRestantes}min"

        // Then
        assertEquals("1h 30min", tiempoFormateado)
    }

    @Test
    fun validarFormatoEmail_emailValido_retornaTrue() {
        // Given
        val email = "usuario@example.com"

        // When
        val esValido = email.contains("@") && email.contains(".")

        // Then
        assertTrue(esValido)
    }

    @Test
    fun validarFormatoEmail_emailInvalido_retornaFalse() {
        // Given
        val email = "usuarioexample.com"

        // When
        val esValido = email.contains("@") && email.contains(".")

        // Then
        assertFalse(esValido)
    }
}

