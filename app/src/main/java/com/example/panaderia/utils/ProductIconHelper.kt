package com.example.panaderia.utils

/**
 * Helper para obtener emojis/iconos relacionados con productos de pastelería
 * basándose en el nombre del producto
 */
object ProductIconHelper {

    fun getIconForProduct(nombreProducto: String): String {
        val nombre = nombreProducto.lowercase()

        return when {
            // Tortas y pasteles
            nombre.contains("chocolate") -> "🍫"
            nombre.contains("vainilla") -> "🍦"
            nombre.contains("fresa") || nombre.contains("frambuesa") -> "🍓"
            nombre.contains("frutas") || nombre.contains("fruta") -> "🍇"
            nombre.contains("manjar") || nombre.contains("dulce de leche") -> "🍯"
            nombre.contains("red velvet") -> "❤️"
            nombre.contains("zanahoria") || nombre.contains("carrot") -> "🥕"
            nombre.contains("limón") || nombre.contains("lemon") -> "🍋"
            nombre.contains("naranja") || nombre.contains("orange") -> "🍊"
            nombre.contains("manzana") || nombre.contains("apple") -> "🍎"
            nombre.contains("coco") || nombre.contains("coconut") -> "🥥"
            nombre.contains("café") || nombre.contains("coffee") || nombre.contains("moka") -> "☕"

            // Tipos específicos de pasteles
            nombre.contains("torta") && nombre.contains("cuadrada") -> "⬛"
            nombre.contains("torta") && nombre.contains("circular") -> "⭕"
            nombre.contains("torta") -> "🎂"
            nombre.contains("pastel") -> "🍰"
            nombre.contains("cheesecake") -> "🧀"
            nombre.contains("tiramisu") || nombre.contains("tiramisú") -> "🇮🇹"

            // Productos individuales
            nombre.contains("cupcake") || nombre.contains("magdalena") -> "🧁"
            nombre.contains("donut") || nombre.contains("dona") -> "🍩"
            nombre.contains("galleta") || nombre.contains("cookie") -> "🍪"
            nombre.contains("brownie") -> "🟫"
            nombre.contains("macaron") -> "🎨"
            nombre.contains("croissant") -> "🥐"
            nombre.contains("pan") -> "🥖"
            nombre.contains("empanada") -> "🥟"

            // Postres
            nombre.contains("mousse") -> "🍮"
            nombre.contains("flan") -> "🍮"
            nombre.contains("helado") || nombre.contains("ice cream") -> "🍨"
            nombre.contains("gelatina") || nombre.contains("jelly") -> "🟣"

            // Características especiales
            nombre.contains("vegano") || nombre.contains("vegan") -> "🌱"
            nombre.contains("sin gluten") || nombre.contains("gluten free") -> "🌾"
            nombre.contains("sin azúcar") || nombre.contains("sugar free") -> "🚫"
            nombre.contains("orgánico") || nombre.contains("organic") -> "🍃"

            // Ocasiones especiales
            nombre.contains("cumpleaños") || nombre.contains("birthday") -> "🎉"
            nombre.contains("boda") || nombre.contains("wedding") -> "💒"
            nombre.contains("navidad") || nombre.contains("christmas") -> "🎄"
            nombre.contains("halloween") -> "🎃"

            // Default: icono genérico de pastelería
            else -> "🎂"
        }
    }

    /**
     * Obtiene múltiples iconos para un producto
     * (útil para productos con múltiples características)
     */
    fun getIconsForProduct(nombreProducto: String, descripcion: String? = null): String {
        val icons = mutableListOf<String>()
        val texto = "$nombreProducto ${descripcion ?: ""}".lowercase()

        // Icono principal del producto
        icons.add(getIconForProduct(nombreProducto))

        // Agregar iconos de características especiales
        if (texto.contains("vegano")) icons.add("🌱")
        if (texto.contains("sin gluten")) icons.add("🌾")
        if (texto.contains("sin azúcar")) icons.add("🚫")
        if (texto.contains("personalizable")) icons.add("✏️")

        return icons.joinToString(" ")
    }

    /**
     * Obtiene un color de fondo sugerido basado en el tipo de producto
     */
    fun getColorForProduct(nombreProducto: String): Long {
        val nombre = nombreProducto.lowercase()

        return when {
            nombre.contains("chocolate") -> 0xFF8B4513 // Marrón chocolate
            nombre.contains("vainilla") -> 0xFFFFF8DC // Crema
            nombre.contains("fresa") || nombre.contains("frambuesa") -> 0xFFFF69B4 // Rosa
            nombre.contains("limón") -> 0xFFFFFACD // Amarillo limón
            nombre.contains("naranja") -> 0xFFFFA500 // Naranja
            nombre.contains("red velvet") -> 0xFFDC143C // Rojo
            nombre.contains("café") -> 0xFF6F4E37 // Café
            nombre.contains("vegano") -> 0xFF90EE90 // Verde claro
            else -> 0xFFFFE4E1 // Rosa pastel (default)
        }
    }
}

