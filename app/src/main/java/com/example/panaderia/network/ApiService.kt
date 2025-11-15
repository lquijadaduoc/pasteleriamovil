package com.example.panaderia.network

import com.example.panaderia.data.model.*
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    // Productos
    @GET("productos")
    suspend fun getProductos(): List<Producto>

    @GET("productos/categoria/{categoria}")
    suspend fun getProductosPorCategoria(@Path("categoria") categoria: String): List<Producto>

    @GET("productos/forma/{forma}")
    suspend fun getProductosPorForma(@Path("forma") forma: String): List<Producto>

    @GET("productos/personalizables")
    suspend fun getProductosPersonalizables(): List<Producto>

    @GET("productos/sin-azucar")
    suspend fun getProductosSinAzucar(): List<Producto>

    @GET("productos/busqueda-avanzada")
    suspend fun busquedaAvanzada(@Query("categoria") categoria: String?, @Query("personalizable") personalizable: Boolean?): List<Producto>

    @GET("productos/buscar")
    suspend fun buscarProductos(@Query("q") query: String): List<Producto>

    @POST("productos")
    suspend fun crearProducto(@Body producto: Producto): Producto

    @PUT("productos/{id}")
    suspend fun actualizarProducto(@Path("id") id: Int, @Body producto: Producto): Producto

    @DELETE("productos/{id}")
    suspend fun eliminarProducto(@Path("id") id: Int)

    // Usuarios
    @POST("usuarios/registro")
    suspend fun registroUsuario(@Body request: UserRegisterRequest): UserResponse

    @POST("usuarios/login")
    suspend fun loginUsuario(@Body request: UserLoginRequest): AuthResponse

    @GET("usuarios/{id}/descuentos")
    suspend fun obtenerDescuentos(@Path("id") userId: String): List<Discount>

    // Pedidos
    @POST("pedidos")
    suspend fun crearPedido(@Body request: OrderRequest): OrderResponse

    @GET("pedidos")
    suspend fun obtenerPedidos(): PedidosResponse

    @GET("pedidos/{numeroPedido}/seguimiento")
    suspend fun seguimientoPedido(@Path("numeroPedido") numeroPedido: String): TrackingResponse

    @PUT("pedidos/{id}/estado")
    suspend fun actualizarEstadoPedido(@Path("id") id: String, @Body body: Map<String, String>): PedidoData

    @GET("pedidos/usuario/{email}")
    suspend fun obtenerPedidosUsuario(@Path("email") email: String): PedidosUsuarioResponse

    // Ventas
    @POST("ventas")
    suspend fun crearVenta(@Body request: VentaRequest): VentaResponse

    @GET("ventas")
    suspend fun obtenerVentas(): VentasResponse

    @GET("ventas/{id}")
    suspend fun obtenerVenta(@Path("id") id: Int): VentaData

    @GET("ventas/hoy")
    suspend fun ventasHoy(): VentasResponse
}
