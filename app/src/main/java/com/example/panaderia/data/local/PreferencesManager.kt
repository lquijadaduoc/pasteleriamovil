package com.example.panaderia.data.local

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * Gestiona el almacenamiento local de datos usando SharedPreferences
 * Persiste sesiones de usuario, carrito de compras y configuraciones
 */
class PreferencesManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREF_NAME,
        Context.MODE_PRIVATE
    )

    private val gson = Gson()

    // ==================== GESTIÓN DE SESIÓN ====================

    /**
     * Guarda los datos del usuario al iniciar sesión
     */
    fun guardarSesion(
        userId: String,
        email: String,
        nombre: String,
        rol: String = "CLIENTE"
    ) {
        prefs.edit().apply {
            putString(KEY_USER_ID, userId)
            putString(KEY_USER_EMAIL, email)
            putString(KEY_USER_NAME, nombre)
            putString(KEY_USER_ROLE, rol)
            putBoolean(KEY_IS_LOGGED_IN, true)
            putLong(KEY_LOGIN_TIMESTAMP, System.currentTimeMillis())
            apply()
        }
    }

    /**
     * Obtiene el ID del usuario logueado
     */
    fun obtenerUserId(): String? = prefs.getString(KEY_USER_ID, null)

    /**
     * Obtiene el email del usuario logueado
     */
    fun obtenerEmail(): String? = prefs.getString(KEY_USER_EMAIL, null)

    /**
     * Obtiene el nombre del usuario logueado
     */
    fun obtenerNombre(): String? = prefs.getString(KEY_USER_NAME, null)

    /**
     * Obtiene el rol del usuario
     */
    fun obtenerRol(): String = prefs.getString(KEY_USER_ROLE, "CLIENTE") ?: "CLIENTE"

    /**
     * Verifica si hay una sesión activa
     */
    fun estaLogueado(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    /**
     * Obtiene el timestamp de inicio de sesión
     */
    fun obtenerTiempoSesion(): Long = prefs.getLong(KEY_LOGIN_TIMESTAMP, 0L)

    /**
     * Cierra la sesión del usuario (mantiene el carrito)
     */
    fun cerrarSesion() {
        val carrito = obtenerCarrito() // Guardar carrito antes de limpiar
        prefs.edit().apply {
            remove(KEY_USER_ID)
            remove(KEY_USER_EMAIL)
            remove(KEY_USER_NAME)
            remove(KEY_USER_ROLE)
            putBoolean(KEY_IS_LOGGED_IN, false)
            remove(KEY_LOGIN_TIMESTAMP)
            apply()
        }
        // Restaurar carrito si no estaba vacío
        if (carrito.isNotEmpty()) {
            guardarCarrito(carrito)
        }
    }

    /**
     * Limpia todos los datos incluyendo carrito
     */
    fun limpiarTodo() {
        prefs.edit().clear().apply()
    }

    // ==================== GESTIÓN DE CARRITO ====================

    /**
     * Item del carrito para serialización
     */
    data class CarritoItem(
        val productoId: Int,
        val nombre: String,
        val precio: Double,
        val cantidad: Int,
        val imagen: String? = null
    )

    /**
     * Guarda el carrito completo
     */
    fun guardarCarrito(items: List<CarritoItem>) {
        val json = gson.toJson(items)
        prefs.edit().putString(KEY_CART_ITEMS, json).apply()
        prefs.edit().putLong(KEY_CART_TIMESTAMP, System.currentTimeMillis()).apply()
    }

    /**
     * Obtiene los items del carrito
     */
    fun obtenerCarrito(): List<CarritoItem> {
        val json = prefs.getString(KEY_CART_ITEMS, null) ?: return emptyList()
        return try {
            val type = object : TypeToken<List<CarritoItem>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    /**
     * Agrega un item al carrito
     */
    fun agregarItemCarrito(item: CarritoItem) {
        val carrito = obtenerCarrito().toMutableList()

        // Buscar si el producto ya existe
        val index = carrito.indexOfFirst { it.productoId == item.productoId }

        if (index >= 0) {
            // Incrementar cantidad si ya existe
            val itemExistente = carrito[index]
            carrito[index] = itemExistente.copy(cantidad = itemExistente.cantidad + item.cantidad)
        } else {
            // Agregar nuevo item
            carrito.add(item)
        }

        guardarCarrito(carrito)
    }

    /**
     * Elimina un item del carrito
     */
    fun eliminarItemCarrito(productoId: Int) {
        val carrito = obtenerCarrito().toMutableList()
        carrito.removeAll { it.productoId == productoId }
        guardarCarrito(carrito)
    }

    /**
     * Actualiza la cantidad de un item
     */
    fun actualizarCantidadItem(productoId: Int, nuevaCantidad: Int) {
        val carrito = obtenerCarrito().toMutableList()
        val index = carrito.indexOfFirst { it.productoId == productoId }

        if (index >= 0) {
            if (nuevaCantidad > 0) {
                carrito[index] = carrito[index].copy(cantidad = nuevaCantidad)
            } else {
                carrito.removeAt(index)
            }
            guardarCarrito(carrito)
        }
    }

    /**
     * Limpia el carrito
     */
    fun limpiarCarrito() {
        prefs.edit().remove(KEY_CART_ITEMS).apply()
        prefs.edit().remove(KEY_CART_TIMESTAMP).apply()
    }

    /**
     * Obtiene la cantidad total de items en el carrito
     */
    fun obtenerCantidadTotalCarrito(): Int {
        return obtenerCarrito().sumOf { it.cantidad }
    }

    /**
     * Obtiene el total del carrito
     */
    fun obtenerTotalCarrito(): Double {
        return obtenerCarrito().sumOf { it.precio * it.cantidad }
    }

    // ==================== CONFIGURACIONES ====================

    /**
     * Guarda la preferencia de tema oscuro
     */
    fun guardarTemaOscuro(oscuro: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_THEME, oscuro).apply()
    }

    /**
     * Obtiene la preferencia de tema oscuro
     */
    fun obtenerTemaOscuro(): Boolean = prefs.getBoolean(KEY_DARK_THEME, false)

    /**
     * Guarda si el usuario quiere recordar sesión
     */
    fun guardarRecordarSesion(recordar: Boolean) {
        prefs.edit().putBoolean(KEY_REMEMBER_SESSION, recordar).apply()
    }

    /**
     * Obtiene si se debe recordar la sesión
     */
    fun obtenerRecordarSesion(): Boolean = prefs.getBoolean(KEY_REMEMBER_SESSION, true)

    /**
     * Guarda el idioma preferido
     */
    fun guardarIdioma(idioma: String) {
        prefs.edit().putString(KEY_LANGUAGE, idioma).apply()
    }

    /**
     * Obtiene el idioma preferido
     */
    fun obtenerIdioma(): String = prefs.getString(KEY_LANGUAGE, "es") ?: "es"

    /**
     * Guarda si es la primera vez que se abre la app
     */
    fun guardarPrimeraVez(esPrimeraVez: Boolean) {
        prefs.edit().putBoolean(KEY_FIRST_TIME, esPrimeraVez).apply()
    }

    /**
     * Verifica si es la primera vez que se abre la app
     */
    fun esPrimeraVez(): Boolean = prefs.getBoolean(KEY_FIRST_TIME, true)

    // ==================== ESTADÍSTICAS ====================

    /**
     * Incrementa el contador de pedidos realizados
     */
    fun incrementarPedidos() {
        val count = prefs.getInt(KEY_ORDER_COUNT, 0)
        prefs.edit().putInt(KEY_ORDER_COUNT, count + 1).apply()
    }

    /**
     * Obtiene la cantidad de pedidos realizados
     */
    fun obtenerCantidadPedidos(): Int = prefs.getInt(KEY_ORDER_COUNT, 0)

    /**
     * Guarda el timestamp de la última sincronización
     */
    fun guardarUltimaSincronizacion() {
        prefs.edit().putLong(KEY_LAST_SYNC, System.currentTimeMillis()).apply()
    }

    /**
     * Obtiene el timestamp de la última sincronización
     */
    fun obtenerUltimaSincronizacion(): Long = prefs.getLong(KEY_LAST_SYNC, 0L)

    companion object {
        private const val PREF_NAME = "panaderia_preferences"

        // Claves de sesión
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_USER_ROLE = "user_role"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_LOGIN_TIMESTAMP = "login_timestamp"

        // Claves de carrito
        private const val KEY_CART_ITEMS = "cart_items"
        private const val KEY_CART_TIMESTAMP = "cart_timestamp"

        // Claves de configuración
        private const val KEY_DARK_THEME = "dark_theme"
        private const val KEY_REMEMBER_SESSION = "remember_session"
        private const val KEY_LANGUAGE = "language"
        private const val KEY_FIRST_TIME = "first_time"

        // Claves de estadísticas
        private const val KEY_ORDER_COUNT = "order_count"
        private const val KEY_LAST_SYNC = "last_sync"
    }
}

