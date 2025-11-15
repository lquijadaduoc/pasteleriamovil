package com.example.panaderia.navigation

sealed class Screen(val route: String, val title: String) {
    object Inicio : Screen("inicio", "Inicio")
    object Catalogo : Screen("catalogo", "Catálogo")
    object Producto : Screen("producto/{productoId}", "Detalle Producto") {
        fun createRoute(productoId: String) = "producto/$productoId"
    }
    object CategoriaProductos : Screen("categoria/{categoriaId}", "Productos") {
        fun createRoute(categoriaId: String) = "categoria/$categoriaId"
    }
    object Registro : Screen("registro", "Registrarse")
    object Login : Screen("login", "Iniciar Sesión")
    object Contacto : Screen("contacto", "Contacto")
    object Carrito : Screen("carrito", "Carrito")
    object Checkout : Screen("checkout", "Checkout")
    object Pedidos : Screen("pedidos", "Mis Pedidos")
    object Usuarios : Screen("usuarios", "Usuarios")
    object Dashboard : Screen("dashboard", "Dashboard")
    object AuthTest : Screen("auth_test", "Prueba Firebase Auth")
    object CrearPedido : Screen("crear_pedido", "Crear Pedido")
    object MantenedorProductos : Screen("mantenedor_productos", "Mantenedor de Productos")
    object VentasDirectas : Screen("ventas_directas", "Ventas Directas")
    object GestionPedidos : Screen("gestion_pedidos", "Gestión de Pedidos")
}
