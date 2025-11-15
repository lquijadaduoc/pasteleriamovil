# 🔍 Guía de Diagnóstico - Pedidos y Ventas no Aparecen

**Fecha:** 15 de noviembre de 2025
**Problemas:** 
1. ❌ Pedidos no aparecen en "Mis Pedidos"
2. ❌ Ventas no aparecen en el Dashboard

---

## 🛠️ Correcciones Aplicadas

### 1. **Logging Detallado Agregado**

He agregado logging exhaustivo a los ViewModels para poder diagnosticar exactamente qué está pasando:

#### CheckoutViewModel (Crear Pedidos)
**Filtro en Logcat:** `CheckoutViewModel`

Ahora verás logs como:
```
D/CheckoutViewModel: === CREANDO PEDIDO ===
D/CheckoutViewModel: Usuario: test@duoc.cl
D/CheckoutViewModel: Items: 2 productos
D/CheckoutViewModel:   - Torta de Chocolate x1 (ID: 1)
D/CheckoutViewModel:   - Pastel Red Velvet x1 (ID: 2)
D/CheckoutViewModel: Total esperado: $53000
D/CheckoutViewModel: Fecha de entrega: 2025-11-18T14:30:00
D/CheckoutViewModel: Observaciones: Dirección: Calle 123...
D/CheckoutViewModel: Enviando request a API...
D/CheckoutViewModel: Respuesta recibida:
D/CheckoutViewModel:   - success: true
D/CheckoutViewModel:   - message: Pedido creado exitosamente
D/CheckoutViewModel:   - pedido: PedidoData(id=5, numeroPedido=PAN-1731695400...)
D/CheckoutViewModel: ✅ PEDIDO CREADO EXITOSAMENTE
D/CheckoutViewModel:   - Número: PAN-1731695400123
D/CheckoutViewModel:   - Total: $47700.0
D/CheckoutViewModel:   - ID: 5
```

#### PedidosViewModel (Cargar Mis Pedidos)
**Filtro en Logcat:** `PedidosViewModel`

Verás logs como:
```
D/PedidosViewModel: Cargando pedidos para usuario: test@duoc.cl
D/PedidosViewModel: Pedidos cargados exitosamente: 3 pedidos
```

#### VentasDirectasViewModel (Registrar Ventas)
**Filtro en Logcat:** `VentasDirectasVM`

Verás logs como:
```
D/VentasDirectasVM: Registrando venta para: Juan Pérez, método: EFECTIVO
D/VentasDirectasVM: Respuesta de venta: success=true, message=...
D/VentasDirectasVM: Datos de venta: VentaData(id=10, total=25000.0...)
D/VentasDirectasVM: Venta exitosa #V20251115123456, Total: 25000.0
```

#### DashboardViewModel (Cargar Estadísticas)
**Filtro en Logcat:** `DashboardViewModel`

Verás logs como:
```
D/DashboardViewModel: === CARGANDO ESTADÍSTICAS DEL DASHBOARD ===
D/DashboardViewModel: Obteniendo pedidos...
D/DashboardViewModel: Pedidos obtenidos: 5
D/DashboardViewModel: Obteniendo ventas del día...
D/DashboardViewModel: Ventas de hoy obtenidas: 3
D/DashboardViewModel: Obteniendo productos...
D/DashboardViewModel: Productos obtenidos: 10
D/DashboardViewModel: Pedidos del día: 5
D/DashboardViewModel: Pedidos pendientes: 2
D/DashboardViewModel: Ventas del día: $75000.0
D/DashboardViewModel: Ventas del mes: $125000.0
D/DashboardViewModel: ✅ Estadísticas cargadas exitosamente
```

---

## 🧪 Pasos para Diagnosticar el Problema

### PASO 1: Crear un Pedido y Verificar Logs

1. **Abre Logcat en Android Studio**
2. **Aplica el filtro:** `CheckoutViewModel`
3. **En la app:**
   - Agrega productos al carrito
   - Ve al Checkout
   - Completa los datos (dirección, teléfono)
   - **Confirma el pedido**

4. **Revisa los logs en tiempo real:**
   - ✅ Deberías ver: `=== CREANDO PEDIDO ===`
   - ✅ Deberías ver el email del usuario
   - ✅ Deberías ver los items
   - ✅ Deberías ver: `Enviando request a API...`
   - ✅ Deberías ver: `Respuesta recibida:`
   - ✅ Deberías ver: `✅ PEDIDO CREADO EXITOSAMENTE`

5. **Si ves el mensaje de éxito:**
   - Copia el **número de pedido** (ejemplo: `PAN-1731695400123`)
   - Copia el **ID del pedido** (ejemplo: `ID: 5`)
   - Copia el **email del usuario** que apareció en los logs

### PASO 2: Verificar Mis Pedidos

1. **Cambia el filtro en Logcat a:** `PedidosViewModel`
2. **En la app:**
   - Ve a "Mis Pedidos"
   - Observa los logs

3. **Analiza los logs:**
   ```
   D/PedidosViewModel: Cargando pedidos para usuario: test@duoc.cl
   D/PedidosViewModel: Pedidos cargados exitosamente: X pedidos
   ```

4. **Posibles escenarios:**

   **A) Si ves "Pedidos cargados exitosamente: 0 pedidos"**
   - ⚠️ **PROBLEMA:** El email del usuario en el pedido NO coincide con el email de Firebase
   - **Verifica:** El email en PASO 1 debe ser EXACTAMENTE igual al email de Firebase
   - **Causa común:** Mayúsculas/minúsculas diferentes

   **B) Si ves error:**
   - ⚠️ **PROBLEMA:** La API no está respondiendo o hay error de conexión
   - Verás el código de error en los logs
   
   **C) Si ves "Pedidos cargados exitosamente: 1 pedidos" o más**
   - ✅ **FUNCIONANDO:** El pedido SÍ se guardó y se está cargando
   - Si no lo ves en pantalla, el problema es de UI, no de API

### PASO 3: Registrar una Venta y Verificar

1. **Cambia el filtro en Logcat a:** `VentasDirectasVM`
2. **En la app:**
   - Ve a "Ventas Directas"
   - Agrega productos al carrito
   - Confirma la venta

3. **Revisa los logs:**
   ```
   D/VentasDirectasVM: Registrando venta para: Cliente Mostrador, método: EFECTIVO
   D/VentasDirectasVM: Respuesta de venta: success=true
   D/VentasDirectasVM: Venta exitosa #V20251115123456, Total: 25000.0
   ```

4. **Copia:**
   - El **número de venta** (ejemplo: `V20251115123456`)
   - El **total** (ejemplo: `25000.0`)

### PASO 4: Verificar Dashboard

1. **Cambia el filtro en Logcat a:** `DashboardViewModel`
2. **En la app:**
   - Ve al Dashboard
   - Observa los logs

3. **Analiza los logs:**
   ```
   D/DashboardViewModel: === CARGANDO ESTADÍSTICAS DEL DASHBOARD ===
   D/DashboardViewModel: Pedidos obtenidos: 5
   D/DashboardViewModel: Ventas de hoy obtenidas: 3
   D/DashboardViewModel: Productos obtenidos: 10
   D/DashboardViewModel: Ventas del día: $75000.0
   D/DashboardViewModel: ✅ Estadísticas cargadas exitosamente
   ```

4. **Verifica:**
   - ¿El número de ventas coincide con lo que esperas?
   - ¿El total de ventas incluye tu venta recién creada?

---

## 🎯 Diagnóstico Rápido

### SI EL PEDIDO SE CREA PERO NO APARECE EN "MIS PEDIDOS":

**Causa #1: Email no coincide** ⚠️ MÁS PROBABLE
- El email usado al crear el pedido NO es el mismo que el de Firebase Auth
- **Solución:** Los logs te mostrarán ambos emails para compararlos

**Causa #2: Deserializador fallando**
- La respuesta de la API no se está parseando correctamente
- **Solución:** Los logs mostrarán el error de parseo

**Causa #3: API no devuelve pedidos del usuario**
- El endpoint `/api/pedidos/usuario/{email}` no está funcionando
- **Solución:** Los logs mostrarán el código HTTP de error

### SI LA VENTA SE CREA PERO NO APARECE EN EL DASHBOARD:

**Causa #1: Dashboard no se está recargando** ⚠️ MÁS PROBABLE
- Después de crear una venta, debes salir y volver a entrar al Dashboard
- O implementar auto-refresh

**Causa #2: Endpoint de ventas del día no funciona**
- La API no está devolviendo ventas
- **Solución:** Los logs mostrarán "Ventas de hoy obtenidas: 0"

---

## 📊 Tabla de Diagnóstico

| Log que ves | Significado | Acción |
|-------------|-------------|--------|
| `✅ PEDIDO CREADO EXITOSAMENTE` | Pedido guardado en la API | ✅ Verificar en "Mis Pedidos" |
| `Pedidos cargados exitosamente: 0` | No hay pedidos para ese email | ⚠️ Verificar que los emails coincidan |
| `Error HTTP 404` | Endpoint no encontrado | ❌ Problema en la API o URL incorrecta |
| `Error de conexión` | No hay red o API caída | ❌ Verificar conectividad |
| `Venta exitosa #V...` | Venta registrada correctamente | ✅ Verificar en Dashboard |
| `Ventas de hoy obtenidas: 0` | No hay ventas hoy | ℹ️ Normal si es el primer uso del día |

---

## 🔧 Endpoints Usados

### Para Pedidos:
- **Crear:** `POST /api/pedidos`
- **Listar por usuario:** `GET /api/pedidos/usuario/{email}`

### Para Ventas:
- **Crear:** `POST /api/ventas`
- **Listar hoy:** `GET /api/ventas/hoy`

### Para Dashboard:
- **Todos los pedidos:** `GET /api/pedidos`
- **Ventas de hoy:** `GET /api/ventas/hoy`
- **Productos:** `GET /api/productos`

---

## ✅ Checklist de Verificación

Cuando crees un pedido, verifica:
- [ ] Los logs muestran `=== CREANDO PEDIDO ===`
- [ ] El email del usuario es correcto
- [ ] Los logs muestran `✅ PEDIDO CREADO EXITOSAMENTE`
- [ ] Anotas el número de pedido
- [ ] Anotas el email del usuario

Cuando vayas a "Mis Pedidos", verifica:
- [ ] Los logs muestran `Cargando pedidos para usuario: [email]`
- [ ] El email coincide con el del pedido creado
- [ ] Los logs muestran cuántos pedidos se cargaron
- [ ] Si es 0, hay problema de coincidencia de email

Cuando crees una venta, verifica:
- [ ] Los logs muestran `Registrando venta...`
- [ ] Los logs muestran `Venta exitosa #V...`
- [ ] Anotas el número y total de la venta

Cuando vayas al Dashboard, verifica:
- [ ] Los logs muestran cuántas ventas se obtuvieron
- [ ] El total de ventas incluye tu venta reciente
- [ ] Si no aparece, sal y vuelve a entrar al Dashboard

---

## 📞 Reporte de Problema

Si después de seguir esta guía el problema persiste, **copia y envíame estos logs:**

1. **Logs al crear pedido** (filtro: `CheckoutViewModel`)
2. **Logs al cargar "Mis Pedidos"** (filtro: `PedidosViewModel`)
3. **Logs al crear venta** (filtro: `VentasDirectasVM`)
4. **Logs al cargar Dashboard** (filtro: `DashboardViewModel`)

Con esos logs podré identificar exactamente dónde está el problema.

---

## 🎯 Siguiente Paso

**AHORA MISMO:**
1. Abre Android Studio
2. Abre Logcat
3. Aplica filtro: `CheckoutViewModel`
4. Crea un pedido en la app
5. **Copia TODOS los logs que aparezcan**
6. Envíamelos para análisis

**Los logs son la clave para resolver esto.** Sin ellos, estoy adivinando. Con ellos, sabré exactamente qué está fallando.

