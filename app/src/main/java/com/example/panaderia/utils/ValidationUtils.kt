package com.example.panaderia.utils

import java.util.regex.Pattern

/**
 * Utilidades para validar campos de formularios
 */
object ValidationUtils {

    // Regex para email
    private val EMAIL_PATTERN = Pattern.compile(
        "[a-zA-Z0-9+._%\\-]{1,256}" +
        "@" +
        "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}" +
        "(" +
        "\\." +
        "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25}" +
        ")+"
    )

    // Regex para teléfono chileno (9 dígitos empezando con 9)
    private val PHONE_PATTERN = Pattern.compile("^9\\d{8}$")

    // Regex solo letras (con tildes y ñ)
    private val LETTERS_PATTERN = Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")

    // Regex solo números
    private val NUMBERS_PATTERN = Pattern.compile("^\\d+$")

    // Regex para RUT chileno
    private val RUT_PATTERN = Pattern.compile("^\\d{1,2}\\.?\\d{3}\\.?\\d{3}\\-?[0-9kK]$")

    /**
     * Valida que el campo no esté vacío
     */
    fun isNotEmpty(text: String): Boolean {
        return text.trim().isNotEmpty()
    }

    /**
     * Valida email
     */
    fun isValidEmail(email: String): Boolean {
        return EMAIL_PATTERN.matcher(email).matches()
    }

    /**
     * Valida teléfono chileno
     */
    fun isValidPhone(phone: String): Boolean {
        val cleanPhone = phone.replace(" ", "").replace("-", "")
        return PHONE_PATTERN.matcher(cleanPhone).matches()
    }

    /**
     * Valida que solo contenga letras
     */
    fun isOnlyLetters(text: String): Boolean {
        return LETTERS_PATTERN.matcher(text).matches()
    }

    /**
     * Valida que solo contenga números
     */
    fun isOnlyNumbers(text: String): Boolean {
        return NUMBERS_PATTERN.matcher(text).matches()
    }

    /**
     * Valida longitud mínima
     */
    fun hasMinLength(text: String, minLength: Int): Boolean {
        return text.length >= minLength
    }

    /**
     * Valida longitud máxima
     */
    fun hasMaxLength(text: String, maxLength: Int): Boolean {
        return text.length <= maxLength
    }

    /**
     * Valida contraseña (mínimo 6 caracteres)
     */
    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    /**
     * Valida que las contraseñas coincidan
     */
    fun passwordsMatch(password: String, confirmPassword: String): Boolean {
        return password == confirmPassword
    }

    /**
     * Valida RUT chileno
     */
    fun isValidRut(rut: String): Boolean {
        val cleanRut = rut.replace(".", "").replace("-", "")
        if (!RUT_PATTERN.matcher(rut).matches()) return false

        return try {
            val rutNumber = cleanRut.substring(0, cleanRut.length - 1).toInt()
            val dv = cleanRut.last().uppercaseChar()
            calculateRutDV(rutNumber) == dv
        } catch (e: Exception) {
            false
        }
    }

    private fun calculateRutDV(rut: Int): Char {
        var suma = 0
        var multiplicador = 2
        var rutTemp = rut

        while (rutTemp > 0) {
            suma += (rutTemp % 10) * multiplicador
            rutTemp /= 10
            multiplicador = if (multiplicador == 7) 2 else multiplicador + 1
        }

        val dv = 11 - (suma % 11)
        return when (dv) {
            11 -> '0'
            10 -> 'K'
            else -> dv.toString()[0]
        }
    }

    /**
     * Valida número decimal positivo
     */
    fun isValidPositiveDecimal(text: String): Boolean {
        return try {
            text.toDouble() > 0
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Valida número entero positivo
     */
    fun isValidPositiveInteger(text: String): Boolean {
        return try {
            text.toInt() > 0
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Valida edad (entre 1 y 120)
     */
    fun isValidAge(age: String): Boolean {
        return try {
            val ageInt = age.toInt()
            ageInt in 1..120
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Formatea RUT chileno
     */
    fun formatRut(rut: String): String {
        val cleanRut = rut.replace(".", "").replace("-", "")
        if (cleanRut.length < 2) return cleanRut

        val dv = cleanRut.last()
        val number = cleanRut.substring(0, cleanRut.length - 1)

        val formatted = StringBuilder()
        var count = 0

        for (i in number.length - 1 downTo 0) {
            if (count == 3) {
                formatted.insert(0, ".")
                count = 0
            }
            formatted.insert(0, number[i])
            count++
        }

        return "$formatted-$dv"
    }

    /**
     * Formatea teléfono chileno
     */
    fun formatPhone(phone: String): String {
        val cleanPhone = phone.replace(" ", "").replace("-", "")
        if (cleanPhone.length != 9) return cleanPhone

        return "${cleanPhone.substring(0, 1)} ${cleanPhone.substring(1, 5)} ${cleanPhone.substring(5)}"
    }

    /**
     * Obtiene mensaje de error para email
     */
    fun getEmailError(email: String): String? {
        return when {
            email.isEmpty() -> "El email es requerido"
            !isValidEmail(email) -> "Email inválido"
            else -> null
        }
    }

    /**
     * Obtiene mensaje de error para contraseña
     */
    fun getPasswordError(password: String): String? {
        return when {
            password.isEmpty() -> "La contraseña es requerida"
            !isValidPassword(password) -> "La contraseña debe tener al menos 6 caracteres"
            else -> null
        }
    }

    /**
     * Obtiene mensaje de error para nombre
     */
    fun getNameError(name: String): String? {
        return when {
            name.isEmpty() -> "El nombre es requerido"
            !isOnlyLetters(name) -> "El nombre solo debe contener letras"
            !hasMinLength(name, 2) -> "El nombre debe tener al menos 2 caracteres"
            else -> null
        }
    }

    /**
     * Obtiene mensaje de error para teléfono
     */
    fun getPhoneError(phone: String): String? {
        return when {
            phone.isEmpty() -> "El teléfono es requerido"
            !isValidPhone(phone) -> "Teléfono inválido (debe ser 9XXXXXXXX)"
            else -> null
        }
    }

    /**
     * Obtiene mensaje de error para precio
     */
    fun getPriceError(price: String): String? {
        return when {
            price.isEmpty() -> "El precio es requerido"
            !isValidPositiveDecimal(price) -> "El precio debe ser un número positivo"
            else -> null
        }
    }

    /**
     * Obtiene mensaje de error para cantidad/stock
     */
    fun getQuantityError(quantity: String): String? {
        return when {
            quantity.isEmpty() -> "La cantidad es requerida"
            !isValidPositiveInteger(quantity) -> "La cantidad debe ser un número entero positivo"
            else -> null
        }
    }
}

