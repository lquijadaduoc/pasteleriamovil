# Cambios en el Sistema de Autenticación

## Fecha: 23 de noviembre de 2025

## Resumen
Se ha actualizado el sistema de autenticación para que coincida completamente con la estructura de datos de Firebase Firestore y se han traducido todos los mensajes de error al español.

## Cambios Implementados

### 1. Estructura de Datos de Firestore Actualizada

Se ha modificado `AuthRepository.kt` para usar la estructura correcta de campos en Firestore:

**Campos implementados:**
- `activo` (booleano): Estado de activación de la cuenta
- `apellido` (cadena): Apellido del usuario
- `createdAt` (timestamp): Fecha de creación de la cuenta
- `displayName` (cadena): Nombre completo para mostrar
- `email` (cadena): Correo electrónico
- `fechaNacimiento` (cadena/null): Fecha de nacimiento
- `isAdmin` (booleano): Indica si el usuario es administrador
- `lastLogin` (timestamp): Última fecha de inicio de sesión
- `nombre` (cadena): **Nombre del usuario (campo principal para mostrar)**
- `provider` (cadena): Proveedor de autenticación (email/google)
- `telefono` (cadena): Número de teléfono
- `updatedAt` (timestamp): Última actualización
- `userType` (cadena): Tipo de usuario (user/admin)

### 2. Uso del Campo "nombre" para Mostrar el Usuario

**Cambios en `AuthRepository.kt`:**
- Método `getUserName()` ahora lee el campo `"nombre"` en lugar de `"name"`
- Método `registerWithEmail()` guarda el nombre en el campo `"nombre"`
- Método `signInWithGoogle()` guarda el nombre en el campo `"nombre"`

**Cambios en `NavigationDrawer.kt`:**
- El drawer ahora muestra `userName` (que viene del campo "nombre") con prioridad sobre `displayName`
- Fallback a `email` si no hay nombre disponible

### 3. Traducción de Mensajes de Error al Español

Se ha agregado una función `translateFirebaseError()` en `AuthRepository.kt` que traduce todos los errores de Firebase:

**Errores traducidos:**
- "no user record" / "user not found" → "No existe una cuenta con este correo electrónico"
- "wrong password" / "password is invalid" → "Contraseña incorrecta"
- "email already in use" → "Este correo electrónico ya está registrado"
- "weak password" → "La contraseña debe tener al menos 6 caracteres"
- "invalid email" / "badly formatted" → "El formato del correo electrónico no es válido"
- "network" / "connection" → "Error de conexión. Verifica tu conexión a internet"
- "too many requests" → "Demasiados intentos fallidos. Intenta de nuevo más tarde"
- "user disabled" → "Esta cuenta ha sido deshabilitada"
- "operation not allowed" → "Esta operación no está permitida"

### 4. Visualización de Errores en la UI

**LoginScreen.kt:**
- Se agregó un Card con estilo de error que muestra el mensaje traducido
- Incluye ícono de advertencia (Warning)
- Aparece debajo del formulario cuando hay un error

**RegistroScreen.kt:**
- Mismo sistema de visualización de errores
- Card con estilo de error consistente con LoginScreen

### 5. Actualización Automática de lastLogin

Ahora se actualiza el campo `lastLogin` automáticamente cuando:
- El usuario inicia sesión con email/contraseña
- El usuario inicia sesión con Google (si ya existe la cuenta)

### 6. Detección de Rol de Administrador

El método `getUserRole()` ahora:
- Lee el campo `isAdmin` (booleano)
- Lee el campo `userType` (cadena)
- Retorna "admin" si `isAdmin` es `true`
- Caso contrario, retorna el valor de `userType`

## Archivos Modificados

1. `/app/src/main/java/com/example/panaderia/auth/AuthRepository.kt`
   - Actualizada estructura de datos de Firestore
   - Agregada función de traducción de errores
   - Actualización automática de lastLogin

2. `/app/src/main/java/com/example/panaderia/ui/screens/LoginScreen.kt`
   - Agregada visualización de errores traducidos

3. `/app/src/main/java/com/example/panaderia/ui/screens/RegistroScreen.kt`
   - Agregada visualización de errores traducidos

## Comportamiento Esperado

### Al Iniciar Sesión:
1. Si las credenciales son incorrectas, se muestra un mensaje en español explicando el error
2. El nombre del usuario se carga desde el campo "nombre" de Firestore
3. Se actualiza el campo lastLogin con la marca de tiempo actual
4. El nombre se muestra en el NavigationDrawer

### Al Registrarse:
1. Se crea un documento en Firestore con todos los campos requeridos
2. El campo "nombre" se llena con el nombre ingresado
3. Los timestamps se establecen automáticamente
4. Si hay un error, se muestra traducido al español

### En el NavigationDrawer:
1. Se muestra: `userName` (del campo "nombre")
2. Fallback 1: `user.displayName`
3. Fallback 2: `user.email`
4. Fallback 3: "Usuario"

## Pruebas Recomendadas

1. **Login con credenciales incorrectas**: Verificar que el mensaje de error esté en español
2. **Login exitoso**: Verificar que se muestre el nombre correcto del campo "nombre"
3. **Registro nuevo**: Verificar que se creen todos los campos en Firestore
4. **Google Sign-In**: Verificar que se cree/actualice el documento correctamente
5. **NavigationDrawer**: Verificar que se muestre el nombre del usuario correctamente

## Notas Adicionales

- Todos los errores de Firebase ahora se muestran en español
- La estructura de datos coincide exactamente con la de Firebase Firestore
- El sistema es compatible con usuarios existentes (fallbacks implementados)
- Los timestamps se manejan con `com.google.firebase.Timestamp.now()`

## Estado de Compilación

✅ **Compilación exitosa** - No hay errores de compilación
⚠️ Solo hay warnings menores (imports no usados, métodos deprecados de UI)

## APK Actualizado

Se ha generado un nuevo APK de debug en:
`app/build/outputs/apk/debug/app-debug.apk`

Para instalarlo en un dispositivo:
```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

