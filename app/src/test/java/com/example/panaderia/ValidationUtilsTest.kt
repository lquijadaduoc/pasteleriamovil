package com.example.panaderia

import com.example.panaderia.utils.ValidationUtils
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para ValidationUtils
 * Valida las funciones de validación de formularios
 */
class ValidationUtilsTest {

    @Test
    fun validarEmail_emailValido_retornaTrue() {
        // Given
        val email = "usuario@example.com"

        // When
        val resultado = ValidationUtils.isValidEmail(email)

        // Then
        assertTrue(resultado)
    }

    @Test
    fun validarEmail_emailInvalido_retornaFalse() {
        // Given
        val email = "usuario@invalido"

        // When
        val resultado = ValidationUtils.isValidEmail(email)

        // Then
        assertFalse(resultado)
    }

    @Test
    fun validarEmail_emailVacio_retornaFalse() {
        // Given
        val email = ""

        // When
        val resultado = ValidationUtils.isValidEmail(email)

        // Then
        assertFalse(resultado)
    }

    @Test
    fun validarTelefono_numeroValido_retornaTrue() {
        // Given
        val telefono = "912345678"

        // When
        val resultado = ValidationUtils.isValidPhone(telefono)

        // Then
        assertTrue(resultado)
    }

    @Test
    fun validarTelefono_numeroInvalido_retornaFalse() {
        // Given
        val telefono = "12345"

        // When
        val resultado = ValidationUtils.isValidPhone(telefono)

        // Then
        assertFalse(resultado)
    }

    @Test
    fun validarPassword_passwordValido_retornaTrue() {
        // Given
        val password = "Password123"

        // When
        val resultado = ValidationUtils.isValidPassword(password)

        // Then
        assertTrue(resultado)
    }

    @Test
    fun validarPassword_passwordCorto_retornaFalse() {
        // Given
        val password = "Pass1"

        // When
        val resultado = ValidationUtils.isValidPassword(password)

        // Then
        assertFalse(resultado)
    }

    @Test
    fun validarCampoNoVacio_campoVacio_retornaFalse() {
        // Given
        val campo = ""

        // When
        val resultado = ValidationUtils.isNotEmpty(campo)

        // Then
        assertFalse(resultado)
    }

    @Test
    fun validarSoloLetras_textoValido_retornaTrue() {
        // Given
        val nombre = "Juan Pérez"

        // When
        val resultado = ValidationUtils.isOnlyLetters(nombre)

        // Then
        assertTrue(resultado)
    }

    @Test
    fun validarSoloLetras_textoConNumeros_retornaFalse() {
        // Given
        val nombre = "Juan123"

        // When
        val resultado = ValidationUtils.isOnlyLetters(nombre)

        // Then
        assertFalse(resultado)
    }

    @Test
    fun validarLongitudMinima_textoValido_retornaTrue() {
        // Given
        val texto = "Hola mundo"

        // When
        val resultado = ValidationUtils.hasMinLength(texto, 5)

        // Then
        assertTrue(resultado)
    }

    @Test
    fun validarPasswordsCoinciden_passwordsIguales_retornaTrue() {
        // Given
        val password1 = "Password123"
        val password2 = "Password123"

        // When
        val resultado = ValidationUtils.passwordsMatch(password1, password2)

        // Then
        assertTrue(resultado)
    }

    @Test
    fun validarPasswordsCoinciden_passwordsDiferentes_retornaFalse() {
        // Given
        val password1 = "Password123"
        val password2 = "Password456"

        // When
        val resultado = ValidationUtils.passwordsMatch(password1, password2)

        // Then
        assertFalse(resultado)
    }
}

