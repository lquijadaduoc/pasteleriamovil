# Release v1.1.0 — Mejoras de UX, validaciones y catálogo

Fecha: 15-Nov-2025

Resumen
-------
Lanzamiento centrado en mejorar la experiencia de usuario y la robustez de la aplicación: validaciones en formularios clave (login, registro y checkout), mejor visualización del catálogo con iconos de producto, corrección de navegación (back) en flujos críticos, y mejoras en la gestión de pedidos y el dashboard de ventas. También se corrigieron problemas de parseo de la API y errores de compilación en la pantalla de gestión de pedidos.

Highlights
----------
- Formularios validados: uso de campos validados (ej. `ValidatedEmailField`) en LoginScreen, RegistroScreen, CheckoutScreen y pantallas relacionadas para prevenir envíos inválidos.
- Iconos en cards de producto: se añadió `ProductIcon()` a las cards del catálogo para mejorar reconocimiento visual.
- Navegación: se solucionaron rutas donde faltaba el botón/acción "atrás" (catálogo → categoría → detalle, landing → detalle). Ahora la navegación permite volver correctamente en todos esos flujos.
- Gestión de pedidos: la vista de pedidos muestra ahora el detalle de los productos asociados cuando se selecciona un pedido.
- Dashboard de ventas: ajustes de layout para evitar que métricas largas se corten; mejor wrapping y truncado controlado.
- Correcciones API: fixes en el parseo de respuestas para alinear con los modelos actuales y asegurar que los productos mostrados provienen de `ProductoRepository`.

Cambios en detalle
------------------
- Formularios (LoginScreen, RegistroScreen, CheckoutScreen, etc.)
  - Reemplazo de `OutlinedTextField` por campos validados (por ejemplo `ValidatedEmailField`) en los campos de correo y otros inputs críticos.
  - Validaciones en tiempo real y mensajes de error más claros.

- Catálogo y Cards de producto
  - Introducción de `ProductIcon()` en las cards de producto.
  - Ajustes de maquetación: mejor espaciado, títulos con ellipsis controlado y mayor legibilidad en pantallas pequeñas.

- LandingPage / Fuente de datos
  - Los productos mostrados provienen de `ProductoRepository`. Si se desea mostrar únicamente datos de la API, actualiza el ViewModel correspondiente para apuntar a la fuente remota.

- Gestión de pedidos (`GestionPedidosScreen`)
  - Correcciones de importaciones ambiguas y sintaxis que impedían la compilación.
  - Al seleccionar un pedido se muestran los productos asociados con cantidades y precios.

- Dashboard de ventas
  - Ajustes en los componentes de texto y contenedores para que métricas largas no se corten ni superpongan.

Bugs y fixes
------------
- Fix: Corrección en el parseo de respuestas de la API con modelos específicos.
- Fix: Errores de importación y ambigüedad en `PedidoData` dentro de `GestionPedidosScreen` que impedían compilar.
- Fix: Añadida navegación "atrás" en flujos donde faltaba, y reparación de rutas duplicadas o mal enlazadas.

Notas de migración / Breaking changes
------------------------------------
- Componentes de input: si tienes pruebas o módulos externos que acceden directamente a `OutlinedTextField`, revisa su compatibilidad con los nuevos componentes validados.
- Modelos: evitar duplicidad de modelos con el mismo nombre en distintos paquetes (p. ej. `PedidoData`); unifica el uso o ajusta imports.
- ViewModel de `LandingPage`: si quieres que la Landing muestre solo productos de la API, actualiza la inyección de dependencias para que apunte a `ProductoRepository` remoto en lugar de datos locales/simulados.

QA / Cómo probar (pasos rápidos)
-------------------------------
1. Formularios
   - Login: introducir email inválido y verificar que aparece la validación y no permite enviar.
   - Registro y Checkout: validar campos obligatorios, formato y validación en tiempo real.

2. Catálogo
   - Abrir catálogo: cada card debe mostrar un icono y el título debería ser legible.
   - Navegación: entrar en una categoría > abrir detalle de producto > verificar que el botón "atrás" regresa a la lista de categoría.

3. LandingPage
   - Confirmar que los productos mostrados coinciden con los datos de `ProductoRepository` o con el ViewModel configurado.

4. Gestión de pedidos
   - Abrir “Mis pedidos”, seleccionar un pedido y verificar que aparece la lista de productos con cantidades y precios.

5. Dashboard de ventas
   - Revisar métricas largas y verificar que no se cortan en distintos tamaños de pantalla.

Archivos sugeridos para limpiar antes del commit final
-----------------------------------------------------
Se recomienda eliminar del índice (mantener localmente) archivos generados y configuraciones locales que no deben versionarse:
- `app/build/`
- `local.properties`
- `.idea/` y archivos `*.iml`
- `google-services.json` (si no quieres mantenerlo en el repositorio)

Comandos recomendados (git)
--------------------------
# Crear tag anotado para la release

```
# Ajusta la rama si no es featureComienzo
git checkout featureComienzo
git pull origin featureComienzo

# Crear tag anotado
git tag -a v1.1.0 -m "v1.1.0 — Mejoras UX, validaciones y catálogo"

# Subir tag al remoto
git push origin v1.1.0
```

# Crear release en GitHub (opcional, usando GitHub CLI `gh`)
```
# Requiere: gh auth login y permisos
gh release create v1.1.0 --title "v1.1.0 — Mejoras de UX, validaciones y catálogo" --notes-file RELEASE_NOTES.md
```

Observaciones finales
---------------------
- He generado este archivo `RELEASE_NOTES.md` en la raíz del proyecto con las notas completas. Si prefieres otro número de versión, dame la versión deseada y actualizo el título y los comandos.
- No puedo ejecutar `git push` desde este entorno (tu terminal local sí puede). Si quieres, te guío paso a paso mientras ejecutas los comandos en tu máquina, o puedo reintentar el push desde aquí aunque puede fallar por la limitación previa.
