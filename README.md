# Pastelería 1000 Sabores - App Android

## 📱 Descripción del Proyecto

Aplicación móvil de e-commerce para la Pastelería 1000 Sabores, una referencia en la repostería chilena con 50 años de historia. La aplicación permite a los usuarios explorar productos, realizar pedidos y disfrutar de promociones especiales.

## 🎨 Diseño Visual

### Colores
- **Crema Pastel** (#FFF5E1) - Color de fondo principal
- **Rosa Suave** (#FFC0CB) - Acentos y elementos interactivos
- **Chocolate** (#8B4513) - Botones y textos principales
- **Marrón Oscuro** (#5D4037) - Texto principal
- **Gris Claro** (#B0BEC5) - Texto secundario
- **Dorado Suave** (#FFD700) - Acentos especiales

### Tipografías
- **Fuente Principal**: Sans Serif (similar a Lato) - Textos generales
- **Fuente de Encabezados**: Cursive (similar a Pacifico) - Títulos y encabezados

## 🏗️ Arquitectura

El proyecto sigue el patrón **MVVM (Model-View-ViewModel)** con Jetpack Compose:

```
app/
├── data/
│   ├── model/          # Modelos de datos (Producto, TipoProducto, etc.)
│   └── repository/     # Repositorios para acceso a datos
├── viewmodel/          # ViewModels para lógica de negocio
├── ui/
│   ├── components/     # Componentes reutilizables (Header, Footer, etc.)
│   ├── screens/        # Pantallas de la app
│   └── theme/          # Tema, colores y tipografías
└── MainActivity.kt     # Actividad principal
```

## ✨ Características Implementadas

### Landing Page
- ✅ Header con navegación y carrito
- ✅ Banner de aniversario (50 años)
- ✅ Hero section con mensaje principal
- ✅ Carrusel de productos destacados
- ✅ Sección de historia (Récord Guinness 1995)
- ✅ Promociones especiales:
  - 50% descuento para mayores de 50 años
  - 10% descuento con código "FELICES50"
  - Torta gratis para estudiantes Duoc UC
- ✅ Impacto comunitario
- ✅ Footer con información de contacto

## 🎯 Requerimientos del Proyecto

### Funcionales (Por Implementar)
- [ ] Registro y autenticación de usuarios
- [ ] Gestión de perfiles de usuario
- [ ] Catálogo completo de productos con filtros
- [ ] Carrito de compras funcional
- [ ] Procesamiento de pedidos
- [ ] Sistema de seguimiento de envíos
- [ ] Personalización de productos

### No Funcionales
- ✅ Diseño responsive y atractivo
- ✅ Uso de Material Design 3
- ✅ Arquitectura MVVM
- ✅ Jetpack Compose

## 🛠️ Tecnologías Utilizadas

- **Kotlin** - Lenguaje de programación
- **Jetpack Compose** - UI moderna y declarativa
- **Material Design 3** - Sistema de diseño
- **ViewModel** - Gestión de estado
- **Coroutines & Flow** - Programación asíncrona
- **StateFlow** - Manejo de estados reactivos

## 📦 Dependencias Principales

```kotlin
// Compose
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.activity:activity-compose:1.8.0")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.1")

// Lifecycle
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
```

## 🚀 Cómo Ejecutar el Proyecto

1. Clona el repositorio
2. Abre el proyecto en Android Studio
3. Sincroniza las dependencias de Gradle
4. Ejecuta la aplicación en un emulador o dispositivo físico (API 28+)

## 📋 Requisitos del Sistema

- **minSdk**: 28 (Android 9.0 Pie)
- **targetSdk**: 36
- **compileSdk**: 36
- **JDK**: 11

## 🎨 Estructura de Datos

### Producto
```kotlin
data class Producto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val imagenUrl: String,
    val tipo: TipoProducto,
    val tamano: Tamano?,
    val forma: FormaProducto?,
    val permitePersonalizacion: Boolean
)
```

## 📱 Pantallas

### Implementadas
- ✅ **Landing Page**: Página principal con información institucional y productos destacados

### Por Implementar
- [ ] Catálogo de productos
- [ ] Detalle de producto
- [ ] Carrito de compras
- [ ] Proceso de checkout
- [ ] Perfil de usuario
- [ ] Historial de pedidos

## 🎯 Próximos Pasos

1. Implementar navegación entre pantallas (Navigation Compose)
2. Crear pantalla de catálogo con filtros
3. Implementar detalle de producto con personalización
4. Desarrollar sistema de carrito de compras
5. Integrar autenticación de usuarios
6. Implementar proceso de checkout
7. Agregar persistencia de datos (Room)
8. Integrar API backend

## 👥 Historia

La Pastelería 1000 Sabores fue fundada en 1975 y es conocida por:
- Participación en Récord Guinness 1995 (torta más grande del mundo)
- 50 años de tradición repostera
- Colaboración con estudiantes de gastronomía de Duoc UC
- Más de 1000 recetas únicas

## 📄 Licencia

Proyecto académico - Pastelería 1000 Sabores © 2025

---

**Desarrollado con ❤️ usando Jetpack Compose**

