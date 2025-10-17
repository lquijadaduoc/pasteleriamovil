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
}
