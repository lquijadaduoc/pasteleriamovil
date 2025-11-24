# 📘 Documentación Técnica - Panadería 1000 Sabores

**Versión:** 1.2.1  
**Última actualización:** Noviembre 2025  
**Desarrolladores:** Luis Quijada Muñoz, David Santibañez Roca

---

## 📋 Tabla de Contenidos

1. [Resumen Ejecutivo](#resumen-ejecutivo)
2. [Arquitectura del Sistema](#arquitectura-del-sistema)
3. [Stack Tecnológico](#stack-tecnológico)
4. [Estructura del Proyecto](#estructura-del-proyecto)
5. [Componentes Principales](#componentes-principales)
6. [Modelos de Datos](#modelos-de-datos)
7. [Servicios y APIs](#servicios-y-apis)
8. [Patrones de Diseño](#patrones-de-diseño)
9. [Configuración y Despliegue](#configuración-y-despliegue)
10. [Testing](#testing)
11. [Seguridad](#seguridad)
12. [Rendimiento y Optimización](#rendimiento-y-optimización)
13. [Mantenimiento y Troubleshooting](#mantenimiento-y-troubleshooting)

---

## 1. Resumen Ejecutivo

**Panadería 1000 Sabores** es una aplicación móvil nativa Android desarrollada con las tecnologías más modernas del ecosistema Android. La aplicación permite la gestión completa de pedidos, ventas e inventario para una panadería, ofreciendo interfaces diferenciadas para clientes y administradores.

### 1.1 Propósito
Facilitar la experiencia de compra para clientes de la panadería y proporcionar herramientas de gestión completas para los administradores.

### 1.2 Alcance
- Plataforma: Android (API 28+)
- Tipo de aplicación: Nativa Android
- Arquitectura: MVVM (Model-View-ViewModel)
- Lenguaje: Kotlin
- UI Framework: Jetpack Compose

---

## 2. Arquitectura del Sistema

### 2.1 Arquitectura General

```
┌─────────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                        │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │   Compose    │  │  Navigation  │  │    Theme     │      │
│  │   Screens    │  │   Component  │  │    System    │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                              ↓↑
┌─────────────────────────────────────────────────────────────┐
│                     VIEWMODEL LAYER                          │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │   Catalogo   │  │   Carrito    │  │   Pedidos    │      │
│  │  ViewModel   │  │  ViewModel   │  │  ViewModel   │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  Dashboard   │  │   Ventas     │  │  Usuarios    │      │
│  │  ViewModel   │  │  ViewModel   │  │  ViewModel   │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                              ↓↑
┌─────────────────────────────────────────────────────────────┐
│                     DOMAIN/DATA LAYER                        │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  Producto    │  │    User      │  │    Order     │      │
│  │ Repository   │  │ Repository   │  │ Repository   │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
│  ┌──────────────┐                                           │
│  │  Categoria   │                                           │
│  │ Repository   │                                           │
│  └──────────────┘                                           │
└─────────────────────────────────────────────────────────────┘
                              ↓↑
┌─────────────────────────────────────────────────────────────┐
│                     NETWORK/DATA SOURCES                     │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │   Retrofit   │  │   Firebase   │  │    Local     │      │
│  │  API Client  │  │   Services   │  │    Cache     │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
```

### 2.2 Patrón MVVM

La aplicación sigue el patrón **Model-View-ViewModel (MVVM)**:

- **Model**: Clases de datos (data classes) y repositorios
- **View**: Composables de Jetpack Compose
- **ViewModel**: Gestión de estado y lógica de negocio

**Ventajas:**
- Separación clara de responsabilidades
- Facilita testing unitario
- UI reactiva y declarativa
- Gestión robusta del ciclo de vida

---

## 3. Stack Tecnológico

### 3.1 Tecnologías Core

| Tecnología | Versión | Propósito |
|-----------|---------|-----------|
| Kotlin | 2.0.21 | Lenguaje de programación principal |
| Android Gradle Plugin | 8.13.0 | Sistema de build |
| Jetpack Compose | BOM 2024.09.00 | Framework de UI declarativo |
| Material 3 | 1.6.8 | Sistema de diseño |

### 3.2 Bibliotecas Android Jetpack

| Biblioteca | Versión | Uso |
|-----------|---------|-----|
| Core KTX | 1.10.1 | Extensiones Kotlin para Android |
| Lifecycle Runtime | 2.6.1 | Gestión del ciclo de vida |
| ViewModel Compose | 2.6.1 | ViewModels con Compose |
| Navigation Compose | 2.7.5 | Navegación entre pantallas |
| Activity Compose | 1.8.0 | Integración con Activities |

### 3.3 Networking y Datos

| Biblioteca | Versión | Uso |
|-----------|---------|-----|
| Retrofit | 2.9.0 | Cliente HTTP REST |
| Gson Converter | 2.9.0 | Serialización JSON |
| OkHttp Logging | 4.9.3 | Logging de peticiones HTTP |
| Coroutines | 1.7.3 | Programación asíncrona |

### 3.4 Firebase Services

| Servicio | Versión | Uso |
|---------|---------|-----|
| Firebase BOM | 33.5.1 | Gestión de versiones Firebase |
| Firebase Auth | 23.2.1 | Autenticación de usuarios |
| Firebase Firestore | 25.1.4 | Base de datos NoSQL |
| Google Play Services Auth | 21.4.0 | Login con Google |

### 3.5 Utilidades

| Biblioteca | Versión | Uso |
|-----------|---------|-----|
| Coil | 2.5.0 | Carga de imágenes |
| Material Icons Extended | 1.6.8 | Iconos Material Design |

### 3.6 Testing

| Biblioteca | Versión | Uso |
|-----------|---------|-----|
| JUnit | 4.13.2 | Framework de testing |
| MockK | 1.13.8 | Mocking para Kotlin |
| Coroutines Test | 1.7.3 | Testing de coroutines |
| Espresso | 3.5.1 | Testing de UI |

---

## 4. Estructura del Proyecto

### 4.1 Organización de Paquetes

```
com.example.panaderia/
│
├── MainActivity.kt                    # Activity principal
│
├── data/                             # Capa de datos
│   ├── model/                        # Modelos de datos
│   │   ├── Producto.kt
│   │   ├── Categoria.kt
│   │   └── ApiDtos.kt
│   └── repository/                   # Repositorios
│       ├── ProductoRepository.kt
│       ├── CategoriaRepository.kt
│       ├── UserRepository.kt
│       └── OrderRepository.kt
│
├── network/                          # Servicios de red
│   ├── ApiService.kt                # Interface Retrofit
│   ├── RetrofitClient.kt            # Configuración Retrofit
│   ├── ApiHealthChecker.kt          # Verificación de API
│   ├── ApiException.kt              # Manejo de errores
│   └── *Deserializer.kt             # Deserializadores personalizados
│
├── viewmodel/                        # ViewModels (MVVM)
│   ├── CatalogoViewModel.kt
│   ├── CarritoViewModel.kt
│   ├── PedidosViewModel.kt
│   ├── DashboardViewModel.kt
│   ├── VentasDirectasViewModel.kt
│   ├── UsuariosViewModel.kt
│   ├── ProductoViewModel.kt
│   ├── CheckoutViewModel.kt
│   ├── HomeViewModel.kt
│   ├── CategoriaProductosViewModel.kt
│   ├── GestionPedidosViewModel.kt
│   └── MantenedorProductosViewModel.kt
│
├── ui/                               # Interfaz de usuario
│   ├── screens/                      # Pantallas Compose
│   │   ├── LoginScreen.kt
│   │   ├── RegistroScreen.kt
│   │   ├── LandingPageScreen.kt
│   │   ├── CatalogoScreen.kt
│   │   ├── ProductoDetalleScreen.kt
│   │   ├── CarritoScreen.kt
│   │   ├── CheckoutScreen.kt
│   │   ├── MisPedidosScreen.kt
│   │   ├── PedidosScreen.kt
│   │   ├── DashboardScreen.kt
│   │   ├── VentasDirectasScreen.kt
│   │   ├── VentasDirectasScreenNew.kt
│   │   ├── MantenedorProductosScreen.kt
│   │   ├── GestionPedidosScreen.kt
│   │   ├── UsuariosScreen.kt
│   │   ├── MantenedorUsuariosScreen.kt
│   │   ├── ContactoScreen.kt
│   │   ├── DiagnosticoApiScreen.kt
│   │   ├── AuthTestScreen.kt
│   │   └── EjemploVibracionScreen.kt
│   └── theme/                        # Tema de la app
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
│
└── navigation/                       # Sistema de navegación
    ├── Screen.kt                     # Definición de rutas
    └── PanaderiaNavigation.kt        # NavHost y lógica
```

### 4.2 Recursos (res/)

```
res/
├── drawable/                         # Imágenes y vectores
├── mipmap/                          # Iconos de launcher
├── values/                          # Recursos de configuración
│   ├── strings.xml                  # Textos de la app
│   ├── colors.xml                   # Colores
│   └── themes.xml                   # Temas
└── xml/                             # Configuraciones XML
```

---

## 5. Componentes Principales

### 5.1 MainActivity

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PanaderiaTheme {
                PanaderiaNavigation()
            }
        }
    }
}
```

**Responsabilidades:**
- Punto de entrada de la aplicación
- Configuración de Compose
- Aplicación del tema
- Inicialización del sistema de navegación

### 5.2 Sistema de Navegación

**Archivo:** `navigation/PanaderiaNavigation.kt`

El sistema de navegación utiliza **Navigation Compose** para gestionar el flujo entre pantallas.

**Rutas Principales:**
- `landing` - Página de bienvenida
- `login` - Inicio de sesión
- `registro` - Registro de usuarios
- `catalogo` - Catálogo de productos
- `producto_detalle/{id}` - Detalle de producto
- `carrito` - Carrito de compras
- `checkout` - Proceso de pago
- `mis_pedidos` - Historial de pedidos del usuario
- `dashboard` - Panel administrativo
- `ventas_directas` - Ventas en tienda física
- `gestion_pedidos` - Gestión de todos los pedidos
- `mantenedor_productos` - CRUD de productos
- `usuarios` - Gestión de usuarios

### 5.3 ViewModels Clave

#### 5.3.1 CatalogoViewModel
**Propósito:** Gestiona el catálogo de productos, búsquedas y filtros.

**Funcionalidades:**
- Cargar lista de productos
- Búsqueda por término
- Filtrado por categoría
- Filtrado por características (sin azúcar, personalizable)

#### 5.3.2 CarritoViewModel
**Propósito:** Gestiona el carrito de compras.

**Funcionalidades:**
- Agregar productos al carrito
- Actualizar cantidades
- Eliminar productos
- Calcular totales
- Aplicar descuentos
- Persistencia del carrito

#### 5.3.3 PedidosViewModel
**Propósito:** Gestiona la creación y seguimiento de pedidos.

**Funcionalidades:**
- Crear nuevos pedidos
- Consultar historial de pedidos
- Seguimiento de estado
- Filtrado por estado/fecha

#### 5.3.4 DashboardViewModel
**Propósito:** Proporciona métricas y estadísticas para administradores.

**Funcionalidades:**
- Estadísticas de ventas
- Pedidos del día
- Indicadores de rendimiento
- Reportes generales

#### 5.3.5 VentasDirectasViewModel
**Propósito:** Gestiona ventas en punto de venta físico.

**Funcionalidades:**
- Registro de ventas directas
- Selección de método de pago
- Generación de comprobantes
- Integración con sistema de ventas

---

## 6. Modelos de Datos

### 6.1 Producto

```kotlin
data class Producto(
    val id: Int = 0,
    val codigo: String = "",
    val nombre: String = "",
    val descripcion: String? = null,
    val precio: Double? = null,
    val imagen: String? = null,
    val imagenUrl: String? = null,
    val stock: Int? = null,
    val tipo: TipoProducto? = null,
    val tipoProducto: TipoProducto? = null,
    val categoria: String? = null,
    val tamano: Tamano? = null,
    val forma: Forma? = null,
    val personalizable: Boolean? = null,
    val sinAzucar: Boolean? = null
)
```

**Campos clave:**
- `id`: Identificador único
- `codigo`: Código del producto
- `nombre`: Nombre descriptivo
- `precio`: Precio en pesos chilenos
- `stock`: Cantidad disponible
- `tipo`/`tipoProducto`: Categoría del producto
- `personalizable`: Si admite personalización
- `sinAzucar`: Si es apto para diabéticos

### 6.2 Enumeraciones

#### TipoProducto
```kotlin
enum class TipoProducto {
    PAN, TORTA, PASTEL, BOLLO, GALLETA, BEBIDA
}
```

#### Tamano
```kotlin
enum class Tamano {
    PEQUENO, MEDIANO, GRANDE
}
```

#### Forma
```kotlin
enum class Forma {
    REDONDO, RECTANGULAR, CUADRADO, OVALADO
}
```

#### EstadoPedido
```kotlin
enum class EstadoPedido {
    PENDIENTE, EN_PREPARACION, LISTO, ENTREGADO, CANCELADO
}
```

### 6.3 DTOs (Data Transfer Objects)

#### UserRegisterRequest
```kotlin
data class UserRegisterRequest(
    val nombre: String,
    val email: String,
    val password: String,
    val esEstudianteDuoc: Boolean
)
```

#### UserLoginRequest
```kotlin
data class UserLoginRequest(
    val email: String,
    val password: String
)
```

#### AuthResponse
```kotlin
data class AuthResponse(
    val token: String?,
    val usuario: UserResponse
)
```

#### PedidoRequest
```kotlin
data class PedidoRequest(
    val usuarioEmail: String,
    val items: List<ItemPedido>,
    val fechaEntrega: String,
    val observaciones: String?,
    val descuento: Double = 0.0
)
```

---

## 7. Servicios y APIs

### 7.1 Backend API REST

**Base URL:** `http://168.197.50.14:8080/api/`

#### Configuración Retrofit

```kotlin
object RetrofitClient {
    private const val BASE_URL = "http://168.197.50.14:8080/api/"
    
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()
    
    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(ApiService::class.java)
    }
}
```

### 7.2 Endpoints Principales

#### Productos

| Método | Endpoint | Descripción | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| GET | `/productos` | Lista todos los productos | - | `List<Producto>` |
| GET | `/productos/categoria/{categoria}` | Productos por categoría | - | `List<Producto>` |
| GET | `/productos/personalizables` | Productos personalizables | - | `List<Producto>` |
| GET | `/productos/sin-azucar` | Productos sin azúcar | - | `List<Producto>` |
| GET | `/productos/buscar?q={query}` | Búsqueda de productos | - | `List<Producto>` |
| POST | `/productos` | Crear producto | `Producto` | `Producto` |
| PUT | `/productos/{id}` | Actualizar producto | `Producto` | `Producto` |
| DELETE | `/productos/{id}` | Eliminar producto | - | - |

#### Usuarios

| Método | Endpoint | Descripción | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| POST | `/usuarios/registro` | Registrar usuario | `UserRegisterRequest` | `UserResponse` |
| POST | `/usuarios/login` | Login de usuario | `UserLoginRequest` | `AuthResponse` |
| GET | `/usuarios/{id}/descuentos` | Descuentos del usuario | - | `DescuentoResponse` |

#### Pedidos

| Método | Endpoint | Descripción | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| POST | `/pedidos` | Crear pedido | `PedidoRequest` | `PedidoResponse` |
| GET | `/pedidos` | Listar todos los pedidos | - | `List<Pedido>` |
| GET | `/pedidos/{numeroPedido}/seguimiento` | Seguimiento de pedido | - | `PedidoDetalle` |
| PUT | `/pedidos/{id}/estado` | Actualizar estado | `EstadoUpdate` | `Pedido` |
| GET | `/pedidos/usuario/{email}` | Pedidos del usuario | - | `List<Pedido>` |

#### Ventas

| Método | Endpoint | Descripción | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| POST | `/ventas` | Registrar venta | `VentaRequest` | `VentaResponse` |
| GET | `/ventas` | Listar ventas | - | `List<Venta>` |
| GET | `/ventas/hoy` | Ventas del día | - | `List<Venta>` |

### 7.3 Firebase Services

#### 7.3.1 Firebase Authentication

**Métodos de autenticación soportados:**
- Email y contraseña
- Google Sign-In

**Inicialización:**
```kotlin
val auth = FirebaseAuth.getInstance()
```

**Registro:**
```kotlin
auth.createUserWithEmailAndPassword(email, password)
    .addOnCompleteListener { task ->
        if (task.isSuccessful) {
            val user = auth.currentUser
            // Usuario registrado
        }
    }
```

**Login:**
```kotlin
auth.signInWithEmailAndPassword(email, password)
    .addOnCompleteListener { task ->
        if (task.isSuccessful) {
            val user = auth.currentUser
            // Usuario autenticado
        }
    }
```

**Google Sign-In:**
```kotlin
val googleSignInOptions = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
    .requestIdToken(getString(R.string.default_web_client_id))
    .requestEmail()
    .build()
```

#### 7.3.2 Firebase Firestore

**Colecciones:**
- `users`: Datos complementarios de usuarios
- `cart`: Carritos de compra persistentes (opcional)

**Estructura de datos:**
```
users/
  {userId}/
    nombre: String
    email: String
    esEstudianteDuoc: Boolean
    esAdmin: Boolean
    fechaRegistro: Timestamp
```

**Operaciones:**
```kotlin
val db = FirebaseFirestore.getInstance()

// Guardar usuario
db.collection("users").document(userId).set(userData)

// Leer usuario
db.collection("users").document(userId).get()
```

### 7.4 Manejo de Errores

#### ApiException
```kotlin
sealed class ApiException(message: String) : Exception(message) {
    class NetworkError : ApiException("Error de red")
    class ServerError(code: Int) : ApiException("Error del servidor: $code")
    class UnknownError : ApiException("Error desconocido")
}
```

#### ApiHealthChecker
Verifica la disponibilidad de la API antes de realizar operaciones críticas.

---

## 8. Patrones de Diseño

### 8.1 MVVM (Model-View-ViewModel)

**Implementación:**
- **Model:** Clases de datos y repositorios
- **View:** Composables (@Composable)
- **ViewModel:** Clases que extienden ViewModel de Jetpack

**Ejemplo:**
```kotlin
@Composable
fun CatalogoScreen(
    viewModel: CatalogoViewModel = viewModel()
) {
    val productos by viewModel.productos.collectAsState()
    
    LazyColumn {
        items(productos) { producto ->
            ProductoCard(producto)
        }
    }
}
```

### 8.2 Repository Pattern

Abstrae la fuente de datos del resto de la aplicación.

**Ejemplo:**
```kotlin
class ProductoRepository {
    private val apiService = RetrofitClient.apiService
    
    suspend fun getProductos(): List<Producto> {
        return apiService.getProductos()
    }
    
    suspend fun buscarProductos(query: String): List<Producto> {
        return apiService.buscarProductos(query)
    }
}
```

### 8.3 Singleton Pattern

Usado para clientes de red y servicios compartidos.

**Ejemplo:**
```kotlin
object RetrofitClient {
    val apiService: ApiService by lazy {
        // Configuración de Retrofit
    }
}
```

### 8.4 Observer Pattern

Implementado mediante StateFlow y LiveData.

**Ejemplo:**
```kotlin
class CarritoViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<ItemCarrito>>(emptyList())
    val items: StateFlow<List<ItemCarrito>> = _items.asStateFlow()
    
    fun agregarItem(item: ItemCarrito) {
        _items.value = _items.value + item
    }
}
```

### 8.5 Factory Pattern

Usado en ViewModels con parámetros.

---

## 9. Configuración y Despliegue

### 9.1 Requisitos del Sistema

#### Desarrollo
- Android Studio Hedgehog (2023.1.1) o superior
- JDK 11 o superior
- Gradle 8.1+
- SDK mínimo: API 28 (Android 9.0)
- SDK objetivo: API 36

#### Dispositivo/Emulador
- Android 9.0 (Pie) o superior
- Conexión a Internet
- Permisos: INTERNET, VIBRATE

### 9.2 Configuración Inicial

#### 1. Clonar el repositorio
```bash
git clone <repository-url>
cd Panaderia
```

#### 2. Configurar Firebase
1. Crear proyecto en [Firebase Console](https://console.firebase.google.com/)
2. Agregar aplicación Android
3. Descargar `google-services.json`
4. Colocar en `app/google-services.json`

#### 3. Configurar variables de entorno
Archivo: `local.properties`
```properties
sdk.dir=/path/to/android/sdk
```

#### 4. Configurar keystore (para release)
Archivo: `keystore.properties` (no incluir en Git)
```properties
storePassword=yourPassword
keyPassword=yourKeyPassword
keyAlias=yourKeyAlias
storeFile=/path/to/keystore.jks
```

### 9.3 Build y Ejecución

#### Debug Build
```bash
./gradlew assembleDebug
```

#### Release Build
```bash
./gradlew assembleRelease
```

#### Instalar en dispositivo
```bash
./gradlew installDebug
```

#### Ejecutar tests
```bash
./gradlew test
./gradlew connectedAndroidTest
```

### 9.4 Script de Preparación de Release

El proyecto incluye `prepare_release.sh` para automatizar el proceso de release:

```bash
#!/bin/bash
./gradlew clean
./gradlew assembleRelease
# Copiar APK a directorio de distribución
```

### 9.5 Configuración de Gradle

#### build.gradle.kts (Project)
```kotlin
buildscript {
    dependencies {
        classpath("com.google.gms:google-services:4.4.0")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
```

#### build.gradle.kts (App Module)
```kotlin
android {
    namespace = "com.example.panaderia"
    compileSdk = 36
    
    defaultConfig {
        applicationId = "com.example.panaderia"
        minSdk = 28
        targetSdk = 36
        versionCode = 3
        versionName = "1.2.1"
    }
    
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}
```

### 9.6 Versionado

**Estrategia:** Semantic Versioning (MAJOR.MINOR.PATCH)

- **MAJOR:** Cambios incompatibles en la API
- **MINOR:** Nueva funcionalidad compatible con versiones anteriores
- **PATCH:** Correcciones de bugs

**Versión actual:** 1.2.1
- Version Code: 3
- Version Name: "1.2.1"

---

## 10. Testing

### 10.1 Estrategia de Testing

#### Unit Tests
**Ubicación:** `app/src/test/java/`

**Framework:** JUnit + MockK

**Ejemplo:**
```kotlin
class CarritoViewModelTest {
    @Test
    fun `agregar item aumenta el contador`() {
        val viewModel = CarritoViewModel()
        val item = ItemCarrito(producto = mockProducto, cantidad = 1)
        
        viewModel.agregarItem(item)
        
        assertEquals(1, viewModel.items.value.size)
    }
}
```

#### Integration Tests
**Ubicación:** `app/src/androidTest/java/`

**Framework:** Espresso + JUnit

**Ejemplo:**
```kotlin
@Test
fun loginFlow_correctCredentials_navigatesToHome() {
    onView(withId(R.id.emailInput)).perform(typeText("test@test.com"))
    onView(withId(R.id.passwordInput)).perform(typeText("password123"))
    onView(withId(R.id.loginButton)).perform(click())
    
    onView(withId(R.id.homeScreen)).check(matches(isDisplayed()))
}
```

#### UI Tests con Compose
```kotlin
@Test
fun catalogoScreen_showsProducts() {
    composeTestRule.setContent {
        CatalogoScreen()
    }
    
    composeTestRule.onNodeWithText("Pan").assertExists()
}
```

### 10.2 Coverage

**Objetivo:** >70% de cobertura de código

**Herramientas:**
- JaCoCo para cobertura de código
- Android Studio Coverage tool

### 10.3 Test de API

**Herramientas recomendadas:**
- Postman
- cURL
- Retrofit Mock

---

## 11. Seguridad

### 11.1 Autenticación

**Método:** Firebase Authentication + JWT (backend)

**Flujo:**
1. Usuario ingresa credenciales
2. Firebase valida y retorna token
3. Token se almacena en memoria (no persistente)
4. Token se envía en cada request al backend

### 11.2 Almacenamiento Seguro

**SharedPreferences Encriptadas:**
```kotlin
val sharedPreferences = EncryptedSharedPreferences.create(
    context,
    "secure_prefs",
    masterKey,
    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
)
```

### 11.3 Comunicación de Red

**HTTPS:** Todas las comunicaciones usan HTTPS (excepto API local en desarrollo)

**Certificate Pinning:** Considerar para producción

### 11.4 Validación de Datos

**Input Validation:**
- Email: Regex pattern
- Contraseña: Mínimo 6 caracteres
- Campos numéricos: Validación de rango

### 11.5 Permisos

**AndroidManifest.xml:**
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.VIBRATE" />
```

### 11.6 ProGuard/R8

**Configuración para ofuscación en release:**
```proguard
-keep class com.example.panaderia.data.model.** { *; }
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
```

---

## 12. Rendimiento y Optimización

### 12.1 Optimización de Imágenes

**Coil con caché:**
```kotlin
AsyncImage(
    model = ImageRequest.Builder(LocalContext.current)
        .data(producto.imagenUrl)
        .crossfade(true)
        .build(),
    contentDescription = producto.nombre
)
```

### 12.2 LazyColumn para Listas

**Ventajas:**
- Renderizado bajo demanda
- Reciclaje de vistas
- Soporte para grandes datasets

```kotlin
LazyColumn {
    items(productos) { producto ->
        ProductoItem(producto)
    }
}
```

### 12.3 Coroutines para Operaciones Asíncronas

```kotlin
viewModelScope.launch {
    val productos = withContext(Dispatchers.IO) {
        repository.getProductos()
    }
    _productos.value = productos
}
```

### 12.4 Remember y derivedStateOf

**Optimización de recomposiciones:**
```kotlin
val filteredProducts = remember(productos, searchQuery) {
    productos.filter { it.nombre.contains(searchQuery, ignoreCase = true) }
}
```

### 12.5 Baseline Profiles

Incluidos para mejorar el rendimiento en el primer lanzamiento.

---

## 13. Mantenimiento y Troubleshooting

### 13.1 Logs y Debugging

**Niveles de Log:**
```kotlin
Log.d("TAG", "Debug message")
Log.i("TAG", "Info message")
Log.w("TAG", "Warning message")
Log.e("TAG", "Error message")
```

**OkHttp Logging:**
```kotlin
HttpLoggingInterceptor().apply {
    level = HttpLoggingInterceptor.Level.BODY
}
```

### 13.2 Problemas Comunes

#### Problema: Error de conexión a API
**Solución:**
1. Verificar URL de la API
2. Comprobar conectividad de red
3. Revisar permisos de Internet
4. Verificar que el backend esté activo

#### Problema: Firebase no inicializa
**Solución:**
1. Verificar `google-services.json` presente
2. Comprobar plugin de Google Services en build.gradle
3. Sincronizar proyecto con Gradle

#### Problema: Crash en producción
**Solución:**
1. Revisar Firebase Crashlytics
2. Analizar stack trace
3. Reproducir en debug
4. Aplicar fix y release patch

### 13.3 Monitoreo

**Herramientas:**
- Firebase Crashlytics: Reportes de crashes
- Firebase Performance: Métricas de rendimiento
- Android Vitals: Métricas de Google Play

### 13.4 Actualizaciones

**Proceso:**
1. Identificar necesidad de actualización
2. Desarrollar en rama feature
3. Testing exhaustivo
4. Incrementar versionCode y versionName
5. Build de release
6. Subir a Google Play Console
7. Release staged o completo

### 13.5 Backup y Recuperación

**Datos críticos:**
- Código fuente: Git
- Configuración Firebase: Firebase Console
- Keystore: Almacenamiento seguro offline
- Base de datos: Backups periódicos del backend

---

## 📞 Contacto y Soporte

**Desarrolladores:**
- Luis Quijada Muñoz
- David Santibañez Roca

**Repositorio:** [GitHub Link]

**Documentación adicional:** README.md

---

## 📄 Licencia

[Especificar tipo de licencia]

---

## 📚 Referencias

- [Android Developers](https://developer.android.com/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Firebase Documentation](https://firebase.google.com/docs)
- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)

---

**Última actualización:** Noviembre 2025

