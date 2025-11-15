# Cómo Crear un Usuario Administrador en Firebase

## Opción 1: Desde la Consola de Firebase (Recomendado)

### Paso 1: Crear el Usuario en Firebase Authentication
1. Ve a la [Consola de Firebase](https://console.firebase.google.com/)
2. Selecciona tu proyecto "Panaderia"
3. En el menú lateral, ve a **Authentication** > **Users**
4. Haz clic en **"Add user"** (Agregar usuario)
5. Ingresa los datos del administrador:
   - **Email**: `admin@panaderia.com`
   - **Password**: Tu contraseña segura (mínimo 6 caracteres)
6. Haz clic en **"Add user"**
7. **Copia el UID del usuario** que se genera automáticamente

### Paso 2: Crear el Documento en Firestore
1. En el menú lateral de Firebase, ve a **Firestore Database**
2. Busca o crea la colección **`users`**
3. Haz clic en **"Add document"**
4. Usa el **UID copiado** como el ID del documento
5. Agrega los siguientes campos:

```
Campo: nombre
Tipo: string
Valor: Administrador

Campo: email
Tipo: string
Valor: admin@panaderia.com

Campo: role
Tipo: string
Valor: admin

Campo: fechaNacimiento
Tipo: string
Valor: 1990-01-01

Campo: promoCode
Tipo: string
Valor: ADMIN2024
```

6. Haz clic en **"Save"**

---

## Opción 2: Desde la App (Más Rápido)

### Paso 1: Registrarse en la App
1. Abre la aplicación Panaderia
2. Ve a **"Registrarse"**
3. Completa el formulario:
   - **Nombre**: Administrador
   - **Email**: admin@panaderia.com
   - **Contraseña**: Tu contraseña segura
   - **Fecha de Nacimiento**: 01/01/1990
   - **Código Promocional**: ADMIN2024 (opcional)
4. Haz clic en **"Crear Cuenta"**
5. El usuario se creará automáticamente

### Paso 2: Promover a Administrador en Firestore
1. Ve a la [Consola de Firebase](https://console.firebase.google.com/)
2. Selecciona tu proyecto "Panaderia"
3. Ve a **Firestore Database**
4. Busca la colección **`users`**
5. Encuentra el documento con el email `admin@panaderia.com`
6. Haz clic en el documento para editarlo
7. Busca el campo **`role`** (si no existe, agrégalo)
8. Cambia el valor a: **`admin`**
9. Guarda los cambios

---

## Verificar que Funciona

1. **Cierra sesión** si ya estás logueado en la app
2. Ve a **"Iniciar Sesión"**
3. Ingresa:
   - **Email**: admin@panaderia.com
   - **Contraseña**: La que configuraste
4. Haz clic en **"Iniciar Sesión"**
5. Una vez dentro, **abre el Drawer** (menú lateral)
6. Deberías ver las opciones de administrador:
   - ✅ **Usuarios**
   - ✅ **Dashboard**
   - ✅ **🧪 Prueba Firebase Auth**

---

## Crear Más Administradores

Repite cualquiera de los procesos anteriores, pero cambia:
- El email: `admin2@panaderia.com`, `admin3@panaderia.com`, etc.
- Asegúrate de que el campo `role` sea `admin` en Firestore

---

## Roles Disponibles

- **`admin`**: Acceso completo a todas las funciones administrativas
- **`user`**: Usuario normal (por defecto)

---

## Estructura Esperada en Firestore

```
users (colección)
  └── {UID del usuario}
      ├── nombre: "Administrador"
      ├── email: "admin@panaderia.com"
      ├── role: "admin"
      ├── fechaNacimiento: "1990-01-01"
      └── promoCode: "ADMIN2024"
```

---

## Solución de Problemas

### El drawer no muestra las opciones de admin
- Verifica que el campo `role` en Firestore esté exactamente como `admin` (en minúsculas)
- Cierra sesión y vuelve a iniciar sesión
- Verifica que estés editando el documento correcto (busca por email)

### No puedo crear el usuario
- Asegúrate de que Firebase Authentication esté habilitado
- Verifica que el método "Email/Password" esté activado en Authentication > Sign-in method
- Asegúrate de que la contraseña tenga al menos 6 caracteres

### El usuario se crea pero no aparece en Firestore
- Verifica que el AuthRepository esté guardando correctamente los datos
- Revisa los logs de la aplicación para ver errores
- Intenta crear el documento manualmente en Firestore siguiendo la Opción 1

