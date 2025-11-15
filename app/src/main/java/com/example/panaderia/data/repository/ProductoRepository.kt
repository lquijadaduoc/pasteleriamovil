@file:Suppress("UNUSED_PARAMETER")

package com.example.panaderia.data.repository

import android.util.Log
import com.example.panaderia.data.model.FormaProducto
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.model.Tamano
import com.example.panaderia.data.model.TipoProducto
import com.example.panaderia.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

class ProductoRepository {

    companion object {
        private const val TAG = "ProductoRepository"
    }

    private val localProducts by lazy { crearProductosLocal() }

    suspend fun obtenerTodosLosProductos(): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductos() },
            fallback = { localProducts },
            errorMessage = "Error obtenerTodosLosProductos"
        )
    }

    suspend fun obtenerProductosDestacados(): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductos().take(6) },
            fallback = { localProducts.take(4) },
            errorMessage = "Error obtenerProductosDestacados"
        )
    }

    suspend fun obtenerProductosPorCategoria(categoriaId: String): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductosPorCategoria(categoriaId) },
            fallback = { localProducts.filter { it.categoria == categoriaId } },
            errorMessage = "Error obtenerProductosPorCategoria: $categoriaId"
        )
    }

    suspend fun obtenerProductosPorForma(forma: String): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductosPorForma(forma) },
            fallback = { localProducts.filter { it.forma?.name == forma } },
            errorMessage = "Error obtenerProductosPorForma: $forma"
        )
    }

    suspend fun obtenerProductosPersonalizables(): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductosPersonalizables() },
            fallback = { localProducts.filter { it.permitePersonalizacion == true } },
            errorMessage = "Error obtenerProductosPersonalizables"
        )
    }

    suspend fun obtenerProductosSinAzucar(): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductosSinAzucar() },
            fallback = { localProducts.take(2) }, // Ejemplo: algunos productos sin azúcar
            errorMessage = "Error obtenerProductosSinAzucar"
        )
    }

    suspend fun busquedaAvanzada(
        categoria: String? = null,
        personalizable: Boolean? = null
    ): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.busquedaAvanzada(categoria, personalizable) },
            fallback = {
                localProducts.filter { producto ->
                    (categoria == null || producto.categoria == categoria) &&
                    (personalizable == null || producto.permitePersonalizacion == personalizable)
                }
            },
            errorMessage = "Error busquedaAvanzada: categoria=$categoria, personalizable=$personalizable"
        )
    }

    suspend fun buscarProductos(query: String): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.buscarProductos(query) },
            fallback = {
                localProducts.filter { producto ->
                    producto.nombre?.contains(query, ignoreCase = true) == true ||
                    producto.descripcion?.contains(query, ignoreCase = true) == true
                }
            },
            errorMessage = "Error buscarProductos: $query"
        )
    }

    suspend fun obtenerProductoPorCodigo(codigo: String): Producto? = withContext(Dispatchers.IO) {
        try {
            Log.d(TAG, "obtenerProductoPorCodigo: Buscando código '$codigo' en la API")
            val productos = RetrofitClient.apiService.getProductos()
            Log.d(TAG, "obtenerProductoPorCodigo: API devolvió ${productos.size} productos")

            // Log de códigos disponibles para depuración
            if (productos.isNotEmpty()) {
                Log.d(TAG, "Códigos disponibles: ${productos.map { it.codigo }.joinToString(", ")}")
            }

            val productoEncontrado = productos.find { it.codigo == codigo }
            if (productoEncontrado != null) {
                Log.d(TAG, "obtenerProductoPorCodigo: Producto encontrado en API: ${productoEncontrado.nombre}")
            } else {
                Log.w(TAG, "obtenerProductoPorCodigo: Producto con código '$codigo' NO encontrado en API, buscando en local")
                val productoLocal = localProducts.find { it.codigo == codigo }
                if (productoLocal != null) {
                    Log.d(TAG, "obtenerProductoPorCodigo: Producto encontrado en local: ${productoLocal.nombre}")
                    return@withContext productoLocal
                } else {
                    Log.e(TAG, "obtenerProductoPorCodigo: Producto con código '$codigo' NO encontrado ni en API ni en local")
                    Log.d(TAG, "Códigos locales disponibles: ${localProducts.map { it.codigo }.joinToString(", ")}")
                }
            }
            productoEncontrado
        } catch (e: Exception) {
            Log.e(TAG, "Error obtenerProductoPorCodigo: $codigo -> ${e.message}", e)
            val productoLocal = localProducts.find { it.codigo == codigo }
            if (productoLocal != null) {
                Log.d(TAG, "obtenerProductoPorCodigo: Usando producto local por error: ${productoLocal.nombre}")
            }
            productoLocal
        }
    }

    suspend fun obtenerProductoPorId(id: Int): Producto? = withContext(Dispatchers.IO) {
        try {
            val productos = RetrofitClient.apiService.getProductos()
            productos.find { it.id == id }
        } catch (e: Exception) {
            Log.e(TAG, "Error obtenerProductoPorId: $id -> ${e.message}", e)
            localProducts.find { it.id == id }
        }
    }

    /**
     * Método auxiliar para hacer llamadas seguras a la API con respaldo local
     */
    private suspend fun <T> safeApiCall(
        apiCall: suspend () -> T,
        fallback: suspend () -> T,
        errorMessage: String
    ): T {
        return try {
            val result = apiCall()
            if (result == null) {
                Log.w(TAG, "$errorMessage: API devolvió null, usando fallback")
                fallback()
            } else {
                result
            }
        } catch (e: SocketTimeoutException) {
            Log.e(TAG, "$errorMessage: Timeout de conexión", e)
            fallback()
        } catch (e: IOException) {
            Log.e(TAG, "$errorMessage: Error de red", e)
            fallback()
        } catch (e: HttpException) {
            Log.e(TAG, "$errorMessage: Error HTTP ${e.code()}", e)
            fallback()
        } catch (e: Exception) {
            Log.e(TAG, "$errorMessage: Error inesperado", e)
            fallback()
        }
    }

    private fun crearProductosLocal(): List<Producto> {
        return listOf(
            Producto(
                id = 1,
                codigo = "TORTA-CHOC-001",
                nombre = "Torta de Chocolate Premium",
                descripcion = "Exquisita torta de chocolate con cobertura de ganache y decoración artesanal",
                precio = 25000.0,
                imagenUrl = "🎂",
                tipo = TipoProducto.TORTA,
                categoria = "tortas",
                tamano = Tamano.GRANDE,
                forma = FormaProducto.CIRCULAR,
                permitePersonalizacion = true
            ),
            Producto(
                id = 2,
                codigo = "PASTEL-RV-002",
                nombre = "Pastel Red Velvet",
                descripcion = "Suave pastel red velvet con queso crema y frutos rojos frescos",
                precio = 28000.0,
                imagenUrl = "🍰",
                tipo = TipoProducto.PASTEL,
                categoria = "pasteles",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CUADRADA,
                permitePersonalizacion = true
            ),
            Producto(
                id = 3,
                codigo = "CUP-VAR-003",
                nombre = "Cupcakes Variados",
                descripcion = "Set de 6 cupcakes con sabores chocolate, vainilla y fresa",
                precio = 15000.0,
                imagenUrl = "🧁",
                tipo = TipoProducto.POSTRE,
                categoria = "postres",
                tamano = Tamano.PEQUENO,
                forma = FormaProducto.CIRCULAR,
                permitePersonalizacion = false
            ),
            Producto(
                id = 4,
                codigo = "GALL-CHIP-004",
                nombre = "Galletas Chocolate Chip",
                descripcion = "Galletas caseras crujientes con chips de chocolate belga",
                precio = 8000.0,
                imagenUrl = "🍪",
                tipo = TipoProducto.GALLETA,
                categoria = "galletas",
                tamano = Tamano.PEQUENO,
                forma = FormaProducto.CIRCULAR,
                permitePersonalizacion = false
            ),
            Producto(
                id = 5,
                codigo = "TORTA-VAIN-005",
                nombre = "Torta de Vainilla Clásica",
                descripcion = "Tradicional torta de vainilla con buttercream y decoración elegante",
                precio = 22000.0,
                imagenUrl = "🎂",
                tipo = TipoProducto.TORTA,
                categoria = "tortas",
                tamano = Tamano.GRANDE,
                forma = FormaProducto.RECTANGULAR,
                permitePersonalizacion = true
            ),
            Producto(
                id = 6,
                codigo = "POSTRE-TRES-006",
                nombre = "Tres Leches",
                descripcion = "Delicioso postre tres leches con canela y crema chantilly",
                precio = 18000.0,
                imagenUrl = "🍮",
                tipo = TipoProducto.POSTRE,
                categoria = "postres",
                tamano = Tamano.MEDIANO,
                forma = FormaProducto.CUADRADA,
                permitePersonalizacion = false
            )
        )
    }
}
