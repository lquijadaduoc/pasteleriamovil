package com.example.panaderia.data.repository

import com.example.panaderia.data.model.OrderRequest
import com.example.panaderia.data.model.OrderResponse
import com.example.panaderia.data.model.PedidoData
import com.example.panaderia.data.model.TrackingResponse
import com.example.panaderia.network.ApiException
import com.example.panaderia.network.RetrofitClient
import retrofit2.HttpException
import java.io.IOException

class OrderRepository {

    suspend fun crearPedido(request: OrderRequest): Result<OrderResponse> {
        return try {
            val res = RetrofitClient.apiService.crearPedido(request)
            Result.success(res)
        } catch (e: HttpException) {
            val code = e.code()
            val errorBody = try { e.response()?.errorBody()?.string() } catch (_: Exception) { null }
            Result.failure(ApiException(httpCode = code, message = e.message(), errorBody = errorBody, cause = e))
        } catch (e: IOException) {
            Result.failure(ApiException(message = "Network error: ${e.message}", cause = e))
        } catch (e: Exception) {
            Result.failure(ApiException(message = e.message ?: "Unknown error", cause = e))
        }
    }

    suspend fun seguimientoPedido(numeroPedido: String): Result<TrackingResponse> {
        return try {
            val res = RetrofitClient.apiService.seguimientoPedido(numeroPedido)
            Result.success(res)
        } catch (e: HttpException) {
            val code = e.code()
            val errorBody = try { e.response()?.errorBody()?.string() } catch (_: Exception) { null }
            Result.failure(ApiException(httpCode = code, message = e.message(), errorBody = errorBody, cause = e))
        } catch (e: IOException) {
            Result.failure(ApiException(message = "Network error: ${e.message}", cause = e))
        } catch (e: Exception) {
            Result.failure(ApiException(message = e.message ?: "Unknown error", cause = e))
        }
    }

    suspend fun actualizarEstadoPedido(id: String, estado: String): Result<PedidoData> {
        return try {
            val estadoBody = mapOf("estado" to estado)
            val res = RetrofitClient.apiService.actualizarEstadoPedido(id, estadoBody)
            Result.success(res)
        } catch (e: HttpException) {
            val code = e.code()
            val errorBody = try { e.response()?.errorBody()?.string() } catch (_: Exception) { null }
            Result.failure(ApiException(httpCode = code, message = e.message(), errorBody = errorBody, cause = e))
        } catch (e: IOException) {
            Result.failure(ApiException(message = "Network error: ${e.message}", cause = e))
        } catch (e: Exception) {
            Result.failure(ApiException(message = e.message ?: "Unknown error", cause = e))
        }
    }

    suspend fun obtenerPedidosUsuario(email: String): Result<List<PedidoData>> {
        return try {
            val response = RetrofitClient.apiService.obtenerPedidosUsuario(email)

            // Verificar si hay error en la respuesta
            if (response.hasError()) {
                Result.failure(
                    ApiException(
                        message = response.error ?: response.message ?: "Error al obtener pedidos",
                        httpCode = 400
                    )
                )
            } else {
                Result.success(response.getPedidosList())
            }
        } catch (e: HttpException) {
            val code = e.code()
            val errorBody = try { e.response()?.errorBody()?.string() } catch (_: Exception) { null }
            Result.failure(ApiException(httpCode = code, message = e.message(), errorBody = errorBody, cause = e))
        } catch (e: IOException) {
            Result.failure(ApiException(message = "Network error: ${e.message}", cause = e))
        } catch (e: Exception) {
            Result.failure(ApiException(message = e.message ?: "Unknown error", cause = e))
        }
    }
}
