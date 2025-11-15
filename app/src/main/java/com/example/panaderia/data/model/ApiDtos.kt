package com.example.panaderia.data.model

import com.google.gson.annotations.SerializedName

data class UserRegisterRequest(
    val nombre: String,
    val apellido: String = "",
    val email: String,
    val password: String,
    val edad: Int,
    val esEstudianteDuoc: Boolean = false
)

data class UserLoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String,
    val userId: String
)

data class UserResponse(
    val id: String,
    val nombre: String,
    val email: String,
    val role: String?
)

data class Discount(
    val codigo: String,
    val descripcion: String,
    val porcentaje: Double
)

// Modelos para Pedidos según API oficial
data class OrderRequest(
    val emailUsuario: String,
    val fechaEntrega: String? = null,  // Formato ISO DateTime
    val observaciones: String? = null,
    val items: List<PedidoItem>
)

data class PedidoItem(
    val productId: Int,
    val cantidad: Int,
    val mensajePersonalizado: String? = null
)

data class OrderResponse(
    val success: Boolean = true,
    val message: String = "",
    val pedido: PedidoData? = null
)

data class PedidoData(
    val id: Int = 0,
    val numeroPedido: String = "",
    val estado: String = "",
    val subtotal: Double = 0.0,
    val descuento: Double = 0.0,
    val total: Double = 0.0,
    val fechaCreacion: String? = null,
    val fechaEntrega: String? = null,
    val observaciones: String? = null,
    val items: List<PedidoItemResponse>? = null
)

data class PedidoItemResponse(
    val id: Int = 0,
    val productId: Int = 0,
    @SerializedName("productoNombre")
    val productoNombre: String? = null,
    val cantidad: Int = 0,
    val precioUnitario: Double = 0.0,
    val mensajePersonalizado: String? = null
)

// Modelos para Ventas según API oficial
data class VentaRequest(
    val emailCliente: String? = null,
    val nombreCliente: String,
    val metodoPago: String,  // EFECTIVO, TARJETA_CREDITO, TARJETA_DEBITO, TRANSFERENCIA
    val observaciones: String? = null,
    val items: List<VentaItem>
)

data class VentaItem(
    val productId: Int,
    val cantidad: Int,
    val mensajePersonalizado: String? = null
)

data class VentaResponse(
    val success: Boolean = true,
    val message: String = "",
    val venta: VentaData? = null
)

data class VentaData(
    val id: Int = 0,
    val numeroVenta: String = "",
    val fechaVenta: String? = null,
    val nombreCliente: String = "",
    val emailCliente: String? = null,
    val subtotal: Double = 0.0,
    val descuento: Double = 0.0,
    val total: Double = 0.0,
    val metodoPago: String = "",
    val estado: String = ""
)

data class ProductoUpdateRequest(
    val codigo: String,
    val nombre: String,
    val descripcion: String? = null,
    val precio: Double? = null,
    val stock: Int? = null,
    val categoria: String? = null,
    val permitePersonalizacion: Boolean? = null
)

data class TrackingResponse(
    val numeroPedido: String,
    val estadoActual: String,
    val eventos: List<TrackingEvent>
)

data class TrackingEvent(
    val fecha: String,
    val estado: String,
    val descripcion: String?
)

// Wrapper para manejar respuesta de pedidos de usuario que puede ser array u objeto con mensaje
data class PedidosUsuarioResponse(
    val pedidos: List<PedidoData>? = null,
    val message: String? = null,
    val error: String? = null,
    val success: Boolean? = null
) {
    // Método helper para obtener la lista de pedidos, vacía si hay error
    fun getPedidosList(): List<PedidoData> = pedidos ?: emptyList()

    fun hasError(): Boolean = error != null || (pedidos == null && message != null && success == false)
}

// Respuesta para lista general de pedidos
data class PedidosResponse(
    val success: Boolean = false,
    val pedidos: List<PedidoData>? = null,
    val message: String? = null
)

// Respuesta para lista de ventas
data class VentasResponse(
    val success: Boolean = false,
    val ventas: List<VentaData>? = null,
    val message: String? = null
)
