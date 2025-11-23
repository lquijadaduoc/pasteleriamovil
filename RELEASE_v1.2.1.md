# 🎉 Release v1.2.1 - Mejoras en Testing y Funcionalidades Iniciales

**Fecha de Lanzamiento:** 23 de Noviembre de 2025  
**Tipo:** Patch Release  
**Estado:** ✅ Estable  
**Rama:** featureComienzo

---

## 🚀 Novedades Principales

### 1️⃣ Mejoras en Testing
Implementación de framework de testing robusto para el proyecto.

**Características:**
- ✅ Integración de MockK para unit testing
- ✅ Testing de arquitectura con androidx.arch.core:core-testing
- ✅ Testing de coroutines con kotlinx-coroutines-test
- ✅ Tests para CarritoViewModel

**Dependencias Agregadas:**
- `io.mockk:mockk:1.13.8`
- `io.mockk:mockk-android:1.13.8`
- `androidx.arch.core:core-testing:2.2.0`
- `org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3`

---

### 2️⃣ Reorganización de Dependencias
Mejora en la estructura de dependencias del proyecto.

**Cambios:**
- ✅ Separación clara de dependencias de testing (Unit Tests)
- ✅ Separación clara de dependencias de instrumentación (Instrumented Tests)
- ✅ Separación de dependencias de debug
- ✅ Mejor organización y comentarios en build.gradle.kts

---

## 📊 Información de Versión

- **versionCode:** 3
- **versionName:** 1.2.1
- **minSdk:** 28
- **targetSdk:** 36
- **compileSdk:** 36

---

## 🔧 Cambios Técnicos

### Archivos Modificados:
- `app/build.gradle.kts` - Actualización de versión y dependencias de testing
- `app/src/test/java/com/example/panaderia/CarritoViewModelTest.kt` - Tests actualizados

---

## 📦 APK

**Ubicación:** `app/build/outputs/apk/debug/app-debug.apk`

---

## 🔗 Historial de Releases

- [v1.2.1](https://github.com/TU_USUARIO/Panaderia/releases/tag/v1.2.1) - Mejoras en Testing *(actual)*
- [v1.2.0](https://github.com/TU_USUARIO/Panaderia/releases/tag/v1.2.0) - Persistencia Local y Vibración
- [v1.0.0](https://github.com/TU_USUARIO/Panaderia/releases/tag/v1.0.0) - Primera Versión Oficial

---

## 👨‍💻 Contribuciones

Rama base: `featureComienzo`

---

**¡Gracias por usar Pastelería 1000 Sabores! 🎂**

