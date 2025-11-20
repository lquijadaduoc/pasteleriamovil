# MAPEO DE TÉCNICAS DE DESARROLLO - CÓDIGO ESPECÍFICO
## Sistema de Gestión de Panadería

Este documento proporciona ejemplos exactos de código mostrando dónde y cómo se implementaron las técnicas de desarrollo enseñadas en la materia.

---

## 1. PROGRAMACIÓN ORIENTADA A OBJETOS

### 1.1 ENCAPSULACIÓN

#### Ejemplo 1: Data Class con Propiedades Privadas
**Ubicación:** `/app/src/main/java/com/example/panaderia/data/model/Producto.kt` (Líneas 8-25)

```kotlin
data class Producto(
    val id: Int = 0,                              // Propiedad inmutable
    private val _nombre: String? = null,          // Propiedad privada
    val descripcion: String? = null,
    val precio: Double? = null,
    val categoria: String? = null,
    val imagenUrl: String? = null,
    val stock: Int? = null,
    val permitePersonalizacion: Boolean? = false,
    val forma: FormaProducto? = null,
    val tamano: Tamano? = null,
    val tipo: TipoProducto? = null
) {
    // Getter público para acceder a la propiedad privada
    val nombre: String?
        get() = _nombre
        
    // Método de validación encapsulado
    fun isAvailable(): Boolean {
        return (stock ?: 0) > 0
    }
    
    // Método para calcular precio con descuento
    fun getPrecioConDescuento(descuento: Double): Double {
        return (precio ?: 0.0) * (1 - descuento)
    }
}
```

**Principios aplicados:**
- Propiedades privadas con getters públicos
- Lógica de negocio encapsulada en métodos
- Validación interna

---

#### Ejemplo 2: ViewModel con Estado Encapsulado
**Ubicación:** `/app/src/main/java/com/example/panaderia/viewmodel/CarritoViewModel.kt` (Líneas 14-40)

```kotlin
class CarritoViewModel : ViewModel() {
    // Estado privado mutable
    private val _items = MutableStateFlow<List<ItemCarrito>>(emptyList())
    // Exposición pública inmutable
    val items: StateFlow<List<ItemCarrito>> = _items.asStateFlow()

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total.asStateFlow()

    // Método público que modifica estado privado
    fun agregarProducto(producto: Producto, cantidad: Int = 1) {
        val existingItem = _items.value.find { it.producto.id == producto.id }

        val updatedItems = if (existingItem != null) {
            _items.value.map { item ->
                if (item.producto.id == producto.id) {
                    item.copy(cantidad = item.cantidad + cantidad)
                } else {
                    item
                }
            }
        } else {
            _items.value + ItemCarrito(producto, cantidad)
        }

        _items.value = updatedItems
        calcularTotal()  // Método privado
    }

    // Método privado de cálculo encapsulado
    private fun calcularTotal() {
        _total.value = _items.value.sumOf {
            (it.producto.precio ?: 0.0) * it.cantidad
        }
    }
}
```

**Principios aplicados:**
- Estado interno privado
- Exposición controlada mediante interfaz pública
- Métodos privados para lógica interna

---

### 1.2 HERENCIA

#### Ejemplo 1: Herencia de ViewModel
**Ubicación:** `/app/src/main/java/com/example/panaderia/viewmodel/` (Múltiples archivos)

```kotlin
// HomeViewModel.kt
class HomeViewModel(
    private val productoRepository: ProductoRepository = ProductoRepository()
) : ViewModel() {  // HERENCIA de ViewModel
    
    private val _productosDestacados = MutableStateFlow<List<Producto>>(emptyList())
    val productosDestacados: StateFlow<List<Producto>> = _productosDestacados.asStateFlow()
    
    init {
        cargarProductosDestacados()
    }
    
    private fun cargarProductosDestacados() {
        viewModelScope.launch {  // Heredado de ViewModel
            _productosDestacados.value = productoRepository.obtenerProductosDestacados()
        }
    }
    
    // Método heredado de ViewModel para limpieza
    override fun onCleared() {
        super.onCleared()
        // Limpieza de recursos si es necesario
    }
}
```

**Herencia aplicada:**
- `HomeViewModel` hereda de `ViewModel`
- Acceso a `viewModelScope` (heredado)
- Override de `onCleared()` para personalización
- Todos los ViewModels siguen esta jerarquía

**Otros ViewModels que heredan:**
- `CarritoViewModel : ViewModel()`
- `CatalogoViewModel : ViewModel()`
- `CheckoutViewModel : ViewModel()`
- `DashboardViewModel : ViewModel()`
- `GestionPedidosViewModel : ViewModel()`
- `PedidosViewModel : ViewModel()`
- `ProductoViewModel : ViewModel()`

---

### 1.3 POLIMORFISMO

#### Ejemplo 1: Polimorfismo con Sealed Classes
**Ubicación:** `/app/src/main/java/com/example/panaderia/data/model/UiState.kt`

```kotlin
// Definición de clase sellada
sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

// Uso en ViewModel
class ProductoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<List<Producto>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Producto>>> = _uiState.asStateFlow()
    
    fun cargarProductos() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val productos = repository.obtenerTodosLosProductos()
                _uiState.value = UiState.Success(productos)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}

// Uso en UI con polimorfismo
@Composable
fun ProductosScreen(viewModel: ProductoViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    
    // Polimorfismo: tratamiento diferente según el tipo
    when (uiState) {
        is UiState.Loading -> LoadingIndicator()
        is UiState.Success -> ProductList((uiState as UiState.Success).data)
        is UiState.Error -> ErrorMessage((uiState as UiState.Error).message)
    }
}
```

**Polimorfismo aplicado:**
- Una referencia `UiState<T>` puede apuntar a `Loading`, `Success` o `Error`
- Comportamiento diferente según el subtipo
- Type safety con generics

---

#### Ejemplo 2: Interfaces y Polimorfismo
**Ubicación:** `/app/src/main/java/com/example/panaderia/data/model/FormaProducto.kt`

```kotlin
// Enumeración que implementa interfaz
enum class FormaProducto(val displayName: String, val emoji: String) {
    REDONDA("Redonda", "⚪"),
    RECTANGULAR("Rectangular", "▭"),
    CUADRADA("Cuadrada", "◻️"),
    ALARGADA("Alargada", "▬");
    
    // Método polimórfico
    fun getDescription(): String = "$emoji $displayName"
}

// Uso polimórfico en función
fun obtenerIconoPorForma(forma: FormaProducto): String {
    return when (forma) {
        FormaProducto.REDONDA -> "🍪"
        FormaProducto.RECTANGULAR -> "🍰"
        FormaProducto.CUADRADA -> "🧈"
        FormaProducto.ALARGADA -> "🥖"
    }
}
```

---

### 1.4 ABSTRACCIÓN

#### Ejemplo 1: Repositorio como Abstracción
**Ubicación:** `/app/src/main/java/com/example/panaderia/data/repository/ProductoRepository.kt` (Líneas 15-95)

```kotlin
class ProductoRepository {
    // Método de abstracción de alto nivel
    suspend fun obtenerTodosLosProductos(): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductos() },
            fallback = { localProducts },
            errorMessage = "Error obtenerTodosLosProductos"
        )
    }
    
    // Abstracción: oculta complejidad de manejo de errores
    private suspend fun <T> safeApiCall(
        apiCall: suspend () -> T,
        fallback: () -> T,
        errorMessage: String
    ): T {
        return try {
            apiCall()
        } catch (e: IOException) {
            Log.e(TAG, "$errorMessage: Error de red", e)
            fallback()
        } catch (e: HttpException) {
            Log.e(TAG, "$errorMessage: Error HTTP ${e.code()}", e)
            fallback()
        } catch (e: SocketTimeoutException) {
            Log.e(TAG, "$errorMessage: Timeout", e)
            fallback()
        } catch (e: Exception) {
            Log.e(TAG, "$errorMessage: Error desconocido", e)
            fallback()
        }
    }
    
    // Abstracción de búsqueda compleja
    suspend fun busquedaAvanzada(
        categoria: String? = null,
        personalizable: Boolean? = null
    ): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { 
                RetrofitClient.apiService.busquedaAvanzada(categoria, personalizable) 
            },
            fallback = {
                localProducts.filter { producto ->
                    (categoria == null || producto.categoria == categoria) &&
                    (personalizable == null || producto.permitePersonalizacion == personalizable)
                }
            },
            errorMessage = "Error busquedaAvanzada"
        )
    }
}
```

**Abstracción aplicada:**
- Los ViewModels no necesitan saber cómo se obtienen los datos
- Detalles de red, cache y manejo de errores están ocultos
- Interfaz simple y clara

---

#### Ejemplo 2: Abstracción en Validaciones
**Ubicación:** `/app/src/main/java/com/example/panaderia/utils/ValidationUtils.kt`

```kotlin
object ValidationUtils {
    // Abstracción de validación de email
    fun isValidEmail(email: String): Boolean {
        // Oculta la complejidad del patrón regex
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    
    // Abstracción de validación de contraseña
    fun isValidPassword(password: String): Boolean {
        // Reglas de negocio encapsuladas
        return password.length >= 6 &&
               password.any { it.isDigit() } &&
               password.any { it.isLetter() }
    }
    
    // Abstracción de validación de RUT chileno
    fun isValidRut(rut: String): Boolean {
        val cleanRut = rut.replace("[^0-9kK]".toRegex(), "")
        if (cleanRut.length < 2) return false
        
        val dv = cleanRut.last().toString()
        val number = cleanRut.dropLast(1).toLongOrNull() ?: return false
        
        return calculateDV(number) == dv
    }
    
    private fun calculateDV(rut: Long): String {
        var sum = 0
        var multiplier = 2
        var tempRut = rut
        
        while (tempRut > 0) {
            sum += (tempRut % 10).toInt() * multiplier
            tempRut /= 10
            multiplier = if (multiplier == 7) 2 else multiplier + 1
        }
        
        val remainder = 11 - (sum % 11)
        return when (remainder) {
            11 -> "0"
            10 -> "K"
            else -> remainder.toString()
        }
    }
}
```

**Abstracción aplicada:**
- Los detalles del algoritmo están ocultos
- API simple y clara
- Reutilización en toda la aplicación

---

## 2. PATRONES DE DISEÑO

### 2.1 PATRÓN MVVM (Model-View-ViewModel)

#### Estructura Completa del Patrón

**Model (Datos)**
```kotlin
// /app/src/main/java/com/example/panaderia/data/model/Producto.kt
data class Producto(
    val id: Int = 0,
    val nombre: String? = null,
    val precio: Double? = null
    // ... más propiedades
)
```

**ViewModel (Lógica de Presentación)**
```kotlin
// /app/src/main/java/com/example/panaderia/viewmodel/CatalogoViewModel.kt
class CatalogoViewModel(
    private val repository: ProductoRepository = ProductoRepository()
) : ViewModel() {
    
    // Estado observable
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    // Lógica de negocio
    fun cargarProductos(categoriaId: String?) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _productos.value = if (categoriaId != null) {
                    repository.obtenerProductosPorCategoria(categoriaId)
                } else {
                    repository.obtenerTodosLosProductos()
                }
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun buscarProductos(query: String) {
        viewModelScope.launch {
            _productos.value = repository.buscarProductos(query)
        }
    }
}
```

**View (UI con Compose)**
```kotlin
// /app/src/main/java/com/example/panaderia/ui/screens/CatalogoScreen.kt
@Composable
fun CatalogoScreen(
    viewModel: CatalogoViewModel = viewModel(),
    onProductClick: (Producto) -> Unit
) {
    // Observación de estado
    val productos by viewModel.productos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    
    Column {
        if (isLoading) {
            CircularProgressIndicator()
        } else {
            LazyColumn {
                items(productos) { producto ->
                    ProductCard(
                        producto = producto,
                        onClick = { onProductClick(producto) }
                    )
                }
            }
        }
    }
    
    // Cargar datos al iniciar
    LaunchedEffect(Unit) {
        viewModel.cargarProductos(null)
    }
}
```

**Flujo de Datos MVVM:**
1. View llama al método del ViewModel
2. ViewModel actualiza el Repository
3. Repository obtiene datos (API o local)
4. ViewModel actualiza el State
5. View observa el State y se redibuja

---

### 2.2 PATRÓN REPOSITORY

#### Implementación Completa
**Ubicación:** `/app/src/main/java/com/example/panaderia/data/repository/ProductoRepository.kt`

```kotlin
class ProductoRepository {
    companion object {
        private const val TAG = "ProductoRepository"
    }

    // Cache local como fuente de datos alternativa
    private val localProducts by lazy { crearProductosLocal() }

    // Operación CRUD: Read All
    suspend fun obtenerTodosLosProductos(): List<Producto> = withContext(Dispatchers.IO) {
        safeApiCall(
            apiCall = { RetrofitClient.apiService.getProductos() },
            fallback = { localProducts },
            errorMessage = "Error obtenerTodosLosProductos"
        )
    }

    // Operación CRUD: Read por criterio
    suspend fun obtenerProductosPorCategoria(categoriaId: String): List<Producto> = 
        withContext(Dispatchers.IO) {
            safeApiCall(
                apiCall = { RetrofitClient.apiService.getProductosPorCategoria(categoriaId) },
                fallback = { localProducts.filter { it.categoria == categoriaId } },
                errorMessage = "Error obtenerProductosPorCategoria: $categoriaId"
            )
        }

    // Operación de búsqueda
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

    // Abstracción de manejo de errores
    private suspend fun <T> safeApiCall(
        apiCall: suspend () -> T,
        fallback: () -> T,
        errorMessage: String
    ): T {
        return try {
            apiCall()
        } catch (e: IOException) {
            Log.e(TAG, "$errorMessage: Error de red", e)
            fallback()
        } catch (e: HttpException) {
            Log.e(TAG, "$errorMessage: Error HTTP ${e.code()}", e)
            fallback()
        } catch (e: Exception) {
            Log.e(TAG, "$errorMessage: Error desconocido", e)
            fallback()
        }
    }

    // Datos locales como fallback
    private fun crearProductosLocal(): List<Producto> {
        return listOf(
            Producto(
                id = 1,
                nombre = "Pan Francés",
                descripcion = "Pan tradicional crujiente",
                precio = 1.5,
                categoria = "PT",
                stock = 50,
                imagenUrl = "🥖"
            ),
            // ... más productos
        )
    }
}
```

**Ventajas del patrón:**
- ✅ Separación de fuentes de datos
- ✅ Testeable (fácil de mockear)
- ✅ Centraliza lógica de acceso
- ✅ Permite cache y sincronización
- ✅ Manejo robusto de errores

---

### 2.3 PATRÓN SINGLETON

#### Ejemplo: RetrofitClient
**Ubicación:** `/app/src/main/java/com/example/panaderia/network/RetrofitClient.kt`

```kotlin
object RetrofitClient {  // object = Singleton en Kotlin
    private const val BASE_URL = "http://10.0.2.2:8080/api/"
    
    // Instancia única de Retrofit
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
    }
    
    // Instancia única de OkHttpClient con interceptores
    private val okHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor)
            .build()
    }
    
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    // API Service singleton
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}
```

**Uso:**
```kotlin
// Siempre devuelve la misma instancia
val service1 = RetrofitClient.apiService
val service2 = RetrofitClient.apiService
// service1 === service2 (misma instancia)
```

---

### 2.4 PATRÓN OBSERVER (con StateFlow)

#### Implementación con Kotlin Flow
**Ubicación:** Todos los ViewModels

```kotlin
// ViewModel como Observable
class CarritoViewModel : ViewModel() {
    // Observable state
    private val _items = MutableStateFlow<List<ItemCarrito>>(emptyList())
    val items: StateFlow<List<ItemCarrito>> = _items.asStateFlow()
    
    fun agregarProducto(producto: Producto) {
        _items.value = _items.value + ItemCarrito(producto, 1)
        // Notifica automáticamente a todos los observadores
    }
}

// UI como Observer
@Composable
fun CarritoScreen(viewModel: CarritoViewModel) {
    // Se suscribe automáticamente a cambios
    val items by viewModel.items.collectAsState()
    
    // Se redibuja cuando items cambia
    LazyColumn {
        items(items) { item ->
            ItemCard(item)
        }
    }
}
```

**Patrón Observer aplicado:**
- ViewModel es el Observable (Subject)
- UI es el Observer
- Notificación automática de cambios
- Desacoplamiento total

---

## 3. GESTIÓN DE ESTADO AVANZADA

### 3.1 StateFlow vs LiveData

#### Implementación con StateFlow
```kotlin
class ProductoViewModel : ViewModel() {
    // StateFlow: Kotlin nativo, más potente
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos.asStateFlow()
    
    // Transformaciones con operadores de Flow
    val productosDisponibles: StateFlow<List<Producto>> = productos
        .map { lista -> lista.filter { it.stock?: 0 > 0 } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val cantidadTotal: StateFlow<Int> = productos
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)
}
```

---

### 3.2 Combinación de Flows

```kotlin
class CheckoutViewModel : ViewModel() {
    private val _subtotal = MutableStateFlow(0.0)
    private val _descuento = MutableStateFlow(0.0)
    private val _costoEnvio = MutableStateFlow(0.0)
    
    // Combina múltiples flows
    val total: StateFlow<Double> = combine(
        _subtotal,
        _descuento,
        _costoEnvio
    ) { subtotal, descuento, envio ->
        subtotal - descuento + envio
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)
}
```

---

## 4. CONSUMO DE APIS REST

### 4.1 Definición de API Service

**Ubicación:** `/app/src/main/java/com/example/panaderia/network/ApiService.kt`

```kotlin
interface ApiService {
    // GET simple
    @GET("productos")
    suspend fun getProductos(): List<Producto>
    
    // GET con path parameter
    @GET("productos/categoria/{id}")
    suspend fun getProductosPorCategoria(
        @Path("id") id: String
    ): List<Producto>
    
    // GET con query parameters
    @GET("productos/buscar")
    suspend fun buscarProductos(
        @Query("q") query: String
    ): List<Producto>
    
    // GET con múltiples query parameters
    @GET("productos/busqueda-avanzada")
    suspend fun busquedaAvanzada(
        @Query("categoria") categoria: String?,
        @Query("personalizable") personalizable: Boolean?
    ): List<Producto>
    
    // POST con body
    @POST("pedidos")
    suspend fun crearPedido(
        @Body pedido: CreatePedidoRequest
    ): PedidoData
    
    // POST con headers
    @POST("users/login")
    @Headers("Content-Type: application/json")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): LoginResponse
    
    // PUT para actualizar
    @PUT("pedidos/{id}/estado")
    suspend fun actualizarEstadoPedido(
        @Path("id") id: String,
        @Body body: Map<String, String>
    ): PedidoData
    
    // DELETE
    @DELETE("productos/{id}")
    suspend fun eliminarProducto(
        @Path("id") id: Int
    ): Response<Void>
}
```

---

### 4.2 Llamadas con Manejo de Errores

```kotlin
class UserRepository {
    suspend fun login(email: String, password: String): Result<Usuario> {
        return withContext(Dispatchers.IO) {
            try {
                val request = LoginRequest(email, password)
                val response = RetrofitClient.apiService.login(request)
                
                if (response.token != null) {
                    Result.success(Usuario(
                        id = response.userId,
                        email = response.email,
                        nombre = response.nombre
                    ))
                } else {
                    Result.failure(Exception("Credenciales inválidas"))
                }
            } catch (e: IOException) {
                Result.failure(Exception("Error de conexión"))
            } catch (e: HttpException) {
                when (e.code()) {
                    401 -> Result.failure(Exception("Credenciales inválidas"))
                    404 -> Result.failure(Exception("Servidor no encontrado"))
                    500 -> Result.failure(Exception("Error del servidor"))
                    else -> Result.failure(Exception("Error HTTP: ${e.code()}"))
                }
            }
        }
    }
}
```

---

## 5. NAVEGACIÓN JERÁRQUICA

### 5.1 Definición de Rutas

**Ubicación:** `/app/src/main/java/com/example/panaderia/navigation/NavGraph.kt`

```kotlin
@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "landing",
        modifier = modifier
    ) {
        // Pantalla inicial
        composable("landing") {
            LandingPage(
                onNavigateToLogin = { navController.navigate("login") },
                onNavigateToRegister = { navController.navigate("registro") },
                onNavigateToCatalog = { navController.navigate("catalogo") },
                onNavigateToProductDetail = { producto ->
                    navController.navigate("producto/${producto.id}")
                }
            )
        }
        
        // Catálogo general
        composable("catalogo") {
            CatalogoScreen(
                onNavigateBack = { navController.popBackStack() },
                onCategoryClick = { categoriaId ->
                    navController.navigate("categoria/$categoriaId")
                }
            )
        }
        
        // Productos por categoría
        composable(
            route = "categoria/{categoriaId}",
            arguments = listOf(
                navArgument("categoriaId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val categoriaId = backStackEntry.arguments?.getString("categoriaId")
            CategoriaProductosScreen(
                categoriaId = categoriaId ?: "",
                onNavigateBack = { navController.popBackStack() },
                onProductClick = { producto ->
                    navController.navigate("producto/${producto.id}")
                }
            )
        }
        
        // Detalle de producto
        composable(
            route = "producto/{productoId}",
            arguments = listOf(
                navArgument("productoId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val productoId = backStackEntry.arguments?.getInt("productoId") ?: 0
            DetalleProductoScreen(
                productoId = productoId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Carrito
        composable("carrito") {
            CarritoScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCheckout = { navController.navigate("checkout") }
            )
        }
        
        // Checkout
        composable("checkout") {
            CheckoutScreen(
                onNavigateBack = { navController.popBackStack() },
                onCheckoutComplete = {
                    navController.navigate("confirmacion") {
                        popUpTo("landing") { inclusive = false }
                    }
                }
            )
        }
    }
}
```

**Jerarquía implementada:**
```
Landing
├── Catálogo
│   ├── Categoría
│   │   └── Producto (Detalle)
│   └── Búsqueda
│       └── Producto (Detalle)
├── Carrito
│   └── Checkout
│       └── Confirmación
├── Login
└── Registro
```

---

## 6. VALIDACIONES INTEGRADAS

### 6.1 Campo de Email Validado

**Ubicación:** `/app/src/main/java/com/example/panaderia/ui/components/ValidatedTextField.kt`

```kotlin
@Composable
fun ValidatedEmailField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Email",
    isError: Boolean = false,
    errorMessage: String = "Email inválido"
) {
    var showError by remember { mutableStateOf(false) }
    
    Column(modifier = modifier) {
        OutlinedTextField(
            value = value,
            onValueChange = {
                onValueChange(it)
                showError = false
            },
            label = { Text(label) },
            singleLine = true,
            isError = isError || (showError && !ValidationUtils.isValidEmail(value)),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth()
        )
        
        if (showError && !ValidationUtils.isValidEmail(value)) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
    
    // Validar cuando pierde el foco
    DisposableEffect(value) {
        onDispose {
            if (value.isNotEmpty()) {
                showError = !ValidationUtils.isValidEmail(value)
            }
        }
    }
}
```

**Uso en pantalla:**
```kotlin
@Composable
fun LoginScreen() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    
    Column {
        ValidatedEmailField(
            value = email,
            onValueChange = { email = it },
            isError = emailError
        )
        
        Button(
            onClick = {
                if (!ValidationUtils.isValidEmail(email)) {
                    emailError = true
                } else {
                    // Proceder con login
                }
            }
        ) {
            Text("Iniciar Sesión")
        }
    }
}
```

---

## RESUMEN

Este documento muestra ejemplos específicos de código donde se aplican las técnicas de desarrollo enseñadas en la materia:

✅ **POO:** Encapsulación, Herencia, Polimorfismo, Abstracción  
✅ **Patrones:** MVVM, Repository, Singleton, Observer  
✅ **Estado:** StateFlow, combine, transformaciones  
✅ **APIs:** Retrofit, manejo de errores, DTOs  
✅ **Navegación:** NavHost, rutas, argumentos  
✅ **Validaciones:** Tiempo real, feedback visual  

Cada técnica está implementada siguiendo las mejores prácticas de la industria y es fácilmente testeable gracias a la arquitectura limpia del proyecto.

---

**Generado:** 19 de Noviembre de 2025  
**Proyecto:** Sistema de Gestión de Panadería

