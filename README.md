# 🍞 Panadería 1000 Sabores

**Aplicación móvil Android para gestión de pedidos y ventas de una panadería**

---

## 👥 Integrantes del Proyecto

- **[Nombre del integrante 1]**
- **[Nombre del integrante 2]**
- **[Nombre del integrante 3]**
- **[Nombre del integrante 4]**

> ⚠️ **Nota:** Por favor, complete los nombres de los integrantes del equipo.

---

## 📱 Descripción de la Aplicación

**Panadería 1000 Sabores** es una aplicación móvil Android desarrollada con Jetpack Compose que permite a los clientes realizar pedidos de productos de panadería y a los administradores gestionar inventario, ventas y pedidos en tiempo real.

### Características Principales

- **Autenticación segura** con Firebase Authentication (Email/Password y Google Sign-In)
- **Catálogo de productos** con categorías y búsqueda avanzada
- **Carrito de compras** con funcionalidad de agregar/eliminar productos
- **Sistema de pedidos** con seguimiento en tiempo real
- **Ventas directas** para administradores
- **Panel de administración** para gestión de productos, usuarios y pedidos
- **Sistema de descuentos** para estudiantes DUOC
- **Personalización de productos** (mensajes personalizados en tortas)
- **Vibración háptica** para feedback de usuario

---

## ⚙️ Funcionalidades

### Para Clientes 👤

1. **Registro e Inicio de Sesión**
   - Registro con email y contraseña
   - Login con Google
   - Recuperación de contraseña
   - Descuentos especiales para estudiantes DUOC

2. **Navegación y Catálogo**
   - Visualización de productos por categorías (Panes, Tortas, Pasteles, etc.)
   - Búsqueda de productos
   - Filtros avanzados (productos sin azúcar, personalizables, etc.)
   - Detalles de productos con imágenes y precios

3. **Carrito de Compras**
   - Agregar/eliminar productos
   - Modificar cantidades
   - Aplicar código de descuento
   - Calcular subtotal y total

4. **Gestión de Pedidos**
   - Crear pedidos con fecha de entrega
   - Agregar observaciones
   - Ver historial de pedidos
   - Seguimiento de estado de pedidos (Pendiente, En Preparación, Listo, Entregado)

### Para Administradores 👨‍💼

1. **Dashboard Administrativo**
   - Estadísticas de ventas
   - Resumen de pedidos del día
   - Indicadores de rendimiento

2. **Gestión de Productos**
   - Crear nuevos productos
   - Editar productos existentes
   - Eliminar productos
   - Categorización y precios

3. **Gestión de Pedidos**
   - Ver todos los pedidos
   - Actualizar estado de pedidos
   - Filtrar por fecha y estado

4. **Ventas Directas**
   - Registrar ventas en tienda física
   - Múltiples métodos de pago (Efectivo, Tarjeta de Crédito/Débito, Transferencia)
   - Imprimir o compartir comprobantes

5. **Gestión de Usuarios**
   - Ver lista de usuarios registrados
   - Gestionar permisos
   - Desactivar usuarios

---

## 🌐 Endpoints Usados

### Endpoints Propios (API Backend)

**Base URL:** `http://168.197.50.14:8080/api/`

#### Productos 🍰

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/productos` | Obtener todos los productos |
| GET | `/productos/categoria/{categoria}` | Productos por categoría |
| GET | `/productos/forma/{forma}` | Productos por forma |
| GET | `/productos/personalizables` | Productos personalizables |
| GET | `/productos/sin-azucar` | Productos sin azúcar |
| GET | `/productos/buscar?q={query}` | Buscar productos |
| POST | `/productos` | Crear nuevo producto |
| PUT | `/productos/{id}` | Actualizar producto |
| DELETE | `/productos/{id}` | Eliminar producto |

#### Usuarios 👤

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/usuarios/registro` | Registrar nuevo usuario |
| POST | `/usuarios/login` | Iniciar sesión |
| GET | `/usuarios/{id}/descuentos` | Obtener descuentos del usuario |

#### Pedidos 📦

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/pedidos` | Crear nuevo pedido |
| GET | `/pedidos` | Obtener todos los pedidos |
| GET | `/pedidos/{numeroPedido}/seguimiento` | Seguimiento de pedido |
| PUT | `/pedidos/{id}/estado` | Actualizar estado del pedido |
| GET | `/pedidos/usuario/{email}` | Pedidos de un usuario específico |

#### Ventas 💰

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/ventas` | Registrar nueva venta |
| GET | `/ventas` | Obtener todas las ventas |
| GET | `/ventas/{id}` | Obtener venta específica |
| GET | `/ventas/hoy` | Ventas del día actual |

### Endpoints Externos

#### Firebase Services 🔥

- **Firebase Authentication** - `https://firebase.google.com/`
  - Autenticación con Email/Password
  - Autenticación con Google Sign-In
  - Gestión de sesiones de usuario

- **Firebase Firestore** - Base de datos NoSQL
  - Almacenamiento de metadatos de usuarios
  - Sincronización en tiempo real
  - Colección: `users` - Datos complementarios de usuarios

- **Google Sign-In API**
  - OAuth 2.0 para autenticación con Google
  - Gestión de tokens de acceso

---

## 🚀 Instrucciones para Ejecutar el Proyecto

### Requisitos Previos

- **Android Studio** Hedgehog (2023.1.1) o superior
- **JDK 11** o superior
- **SDK de Android** (API 28 o superior)
- **Gradle 8.0** o superior
- Conexión a Internet para descargar dependencias

### Pasos de Instalación

1. **Clonar el repositorio**
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd Panaderia
   ```

2. **Abrir el proyecto en Android Studio**
   - Abrir Android Studio
   - Seleccionar "Open an Existing Project"
   - Navegar a la carpeta del proyecto y abrirla
   - Esperar a que Gradle sincronice las dependencias

3. **Configurar Firebase (Importante)**
   
   El archivo `google-services.json` ya está incluido en el proyecto en:
   - `/app/google-services.json`
   
   Si necesitas usar tu propia configuración de Firebase:
   - Ve a [Firebase Console](https://console.firebase.google.com/)
   - Crea un nuevo proyecto o usa uno existente
   - Agrega una aplicación Android con el package name: `com.example.panaderia`
   - Descarga el archivo `google-services.json`
   - Reemplaza el archivo existente en la carpeta `app/`

4. **Configurar la Base URL del API (Opcional)**
   
   Si el servidor API está en una dirección diferente, edita el archivo:
   ```
   app/src/main/java/com/example/panaderia/network/RetrofitClient.kt
   ```
   Modifica la constante `BASE_URL`:
   ```kotlin
   private const val BASE_URL = "http://TU_IP:8080/api/"
   ```

5. **Sincronizar Gradle**
   - En Android Studio, haz clic en: `File > Sync Project with Gradle Files`
   - Espera a que termine la sincronización

6. **Ejecutar la aplicación**
   
   **Opción A - En un dispositivo físico:**
   - Habilita las opciones de desarrollador en tu dispositivo Android
   - Activa la depuración USB
   - Conecta el dispositivo a tu computadora
   - En Android Studio, selecciona tu dispositivo en la lista de dispositivos
   - Haz clic en el botón "Run" (▶️) o presiona `Shift + F10`

   **Opción B - En un emulador:**
   - En Android Studio, abre el AVD Manager: `Tools > Device Manager`
   - Crea un dispositivo virtual o selecciona uno existente
   - Inicia el emulador
   - Haz clic en el botón "Run" (▶️) o presiona `Shift + F10`

7. **Credenciales de prueba**
   
   **Usuario Administrador:**
   - Email: `admin@panaderia.com`
   - Password: `admin123`
   
   **Usuario Cliente:**
   - Puedes registrarte desde la app o usar:
   - Email: `cliente@test.com`
   - Password: `test123`

---

## 📦 APK Firmado

### Ubicación del APK

El APK firmado para producción se encuentra en:

```
/app/release/app-release.apk
```

**Información del APK:**
- **Versión:** 1.2.1 (versionCode: 3)
- **Tamaño:** 52 MB
- **MinSDK:** Android 9 (API 28)
- **TargetSDK:** Android 14 (API 36)

### Instalación del APK

Para instalar el APK en un dispositivo Android:

1. **Transferir el APK al dispositivo:**
   - Por cable USB
   - Por email
   - Por Google Drive, etc.

2. **Habilitar instalación de fuentes desconocidas:**
   - Ve a: `Configuración > Seguridad > Fuentes desconocidas`
   - Activa la opción para permitir instalación de apps de fuentes desconocidas

3. **Instalar:**
   - Abre el archivo APK en tu dispositivo
   - Toca "Instalar"
   - Espera a que termine la instalación
   - Abre la aplicación

### 🔐 Archivo de Firma (.jks)

> ⚠️ **IMPORTANTE - Seguridad**
> 
> El archivo `.jks` (Java KeyStore) contiene las claves de firma de la aplicación y **NO debe ser compartido públicamente** ni subido a repositorios públicos por razones de seguridad.

**Ubicación del archivo .jks:**

```
/claveAndroid.jks
```

El archivo de firma `claveAndroid.jks` (2.6 KB) se encuentra en la raíz del proyecto.

> **⚠️ NOTA IMPORTANTE:** Este archivo debe estar incluido en `.gitignore` para evitar subirlo a repositorios públicos.

**Información del KeyStore:**
- **Archivo:** `claveAndroid.jks`
- **Ubicación:** Raíz del proyecto
- **Tamaño:** 2.6 KB
- **Alias:** [Especificar el alias usado]

**Configuración de firma en `app/build.gradle.kts`:**

```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("../claveAndroid.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD") ?: project.findProperty("keystorePassword") as String?
            keyAlias = System.getenv("KEY_ALIAS") ?: project.findProperty("keyAlias") as String?
            keyPassword = System.getenv("KEY_PASSWORD") ?: project.findProperty("keyPassword") as String?
        }
    }
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}
```

**Para generar un nuevo keystore (si es necesario):**

```bash
keytool -genkey -v -keystore claveAndroid.jks \
  -alias android-key -keyalg RSA -keysize 2048 -validity 10000
```

> **Nota:** Las contraseñas deben guardarse en `local.properties` o variables de entorno, nunca en el código fuente.

---

## 💻 Código Fuente

### Estructura del Proyecto

```
Panaderia/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/panaderia/
│   │   │   │   ├── auth/                    # Autenticación Firebase
│   │   │   │   ├── data/
│   │   │   │   │   ├── local/              # SharedPreferences
│   │   │   │   │   ├── model/              # Modelos de datos
│   │   │   │   │   └── repository/         # Repositorios
│   │   │   │   ├── navigation/             # Navegación Compose
│   │   │   │   ├── network/                # Retrofit + API Service
│   │   │   │   ├── ui/
│   │   │   │   │   ├── components/         # Componentes reutilizables
│   │   │   │   │   ├── screens/            # Pantallas de la app
│   │   │   │   │   └── theme/              # Tema y estilos
│   │   │   │   ├── utils/                  # Utilidades
│   │   │   │   ├── viewmodel/              # ViewModels
│   │   │   │   ├── MainActivity.kt
│   │   │   │   └── PanaderiaApp.kt
│   │   │   ├── res/                         # Recursos (layouts, strings, etc.)
│   │   │   └── AndroidManifest.xml
│   │   ├── androidTest/                     # Tests instrumentados
│   │   └── test/                            # Tests unitarios
│   ├── build.gradle.kts
│   └── google-services.json
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

### Tecnologías Utilizadas

#### Frontend (Android)
- **Kotlin** - Lenguaje de programación
- **Jetpack Compose** - UI moderna y declarativa
- **Material Design 3** - Sistema de diseño
- **Navigation Compose** - Navegación entre pantallas
- **Coil** - Carga de imágenes
- **Coroutines** - Programación asíncrona

#### Networking
- **Retrofit** - Cliente HTTP
- **OkHttp** - Interceptores y logging
- **Gson** - Serialización JSON

#### Backend Services
- **Firebase Authentication** - Autenticación de usuarios
- **Firebase Firestore** - Base de datos NoSQL
- **Google Sign-In** - OAuth2

#### Testing
- **JUnit** - Framework de testing
- **MockK** - Mocking para Kotlin
- **Espresso** - Tests de UI
- **Compose Test** - Testing de Compose

#### Arquitectura
- **MVVM** (Model-View-ViewModel)
- **Repository Pattern**
- **Dependency Injection** (manual)
- **Single Activity Architecture**

---

## 📂 Microservicios

El backend de la aplicación consiste en una API REST desarrollada con Spring Boot que expone los endpoints documentados anteriormente.

**Repositorio del Backend:**
```
[URL_DEL_REPOSITORIO_DEL_BACKEND]
```

> ⚠️ **Nota:** Por favor, proporcione el enlace al repositorio del código fuente de los microservicios/backend.

**Características del Backend:**
- API RESTful con Spring Boot
- Base de datos relacional (MySQL/PostgreSQL)
- Autenticación JWT
- Validación de datos
- Manejo de errores
- Logging

---

## 🧪 Testing

### Ejecutar Tests Unitarios

```bash
./gradlew test
```

### Ejecutar Tests Instrumentados

```bash
./gradlew connectedAndroidTest
```

### Cobertura de Tests

El proyecto incluye tests para:
- ViewModels
- Repositorios
- Validaciones
- Lógica de negocio

---

## 🔧 Configuración Adicional

### Variables de Entorno

Crea un archivo `local.properties` en la raíz del proyecto (no se sube a Git):

```properties
# API Configuration
api.base.url=http://168.197.50.14:8080/api/

# Keystore Configuration (for release builds)
keystore.file=path/to/your/keystore.jks
keystore.password=your_store_password
key.alias=your_key_alias
key.password=your_key_password
```

### Permisos de Android

La aplicación requiere los siguientes permisos (ya configurados en `AndroidManifest.xml`):

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.VIBRATE" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

---

## 🐛 Troubleshooting

### Problemas Comunes

1. **Error de sincronización de Gradle**
   - Solución: `File > Invalidate Caches / Restart`

2. **Error de Firebase**
   - Verifica que `google-services.json` esté en la carpeta `app/`
   - Verifica que el package name coincida

3. **Error de conexión al API**
   - Verifica que el servidor backend esté corriendo
   - Verifica la URL en `RetrofitClient.kt`
   - Si usas emulador, usa `10.0.2.2` en lugar de `localhost`

4. **Error de certificado SSL**
   - Para desarrollo, el API usa HTTP (no HTTPS)
   - Verifica la configuración de `networkSecurityConfig`

---

## 📄 Licencia

[Especificar la licencia del proyecto]

---

## 📞 Contacto y Soporte

Para reportar bugs o solicitar nuevas funcionalidades, por favor crea un issue en el repositorio.

---

## 🎯 Roadmap y Mejoras Futuras

- [ ] Implementar pagos en línea
- [ ] Notificaciones push
- [ ] Modo offline con caché local
- [ ] Soporte multi-idioma
- [ ] Programa de fidelidad y puntos
- [ ] Reseñas y calificaciones de productos
- [ ] Chat en tiempo real con soporte
- [ ] Integración con sistemas de delivery

---

**Última actualización:** Noviembre 2025

---

## 🙏 Agradecimientos

Agradecimientos especiales a:
- DUOC UC por el apoyo educativo
- Firebase por los servicios de backend
- La comunidad de Android Developers

---

<div align="center">
  <p><strong>🍞 Panadería 1000 Sabores - Hecho con ❤️ por [Nombres del Equipo]</strong></p>
</div>

