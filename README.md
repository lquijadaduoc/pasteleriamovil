# 🍰 Pastelería Mil Sabores - App Android

**Aplicación móvil para gestión de pedidos de pastelería**

[![Version](https://img.shields.io/badge/version-1.2.1-blue.svg)](https://github.com/lquijadaduoc/Panaderia/releases)
[![Status](https://img.shields.io/badge/status-en%20desarrollo-yellow.svg)]()
[![Kotlin](https://img.shields.io/badge/kotlin-1.9.0-purple.svg)](https://kotlinlang.org/)

---

## 📱 Acerca del Proyecto

Aplicación Android nativa para la gestión de pedidos en una pastelería, permitiendo a los usuarios navegar por el catálogo de productos y gestionar su carrito de compras.

---

## ✨ Características Principales

### 🛒 Gestión de Carrito
- Agregar productos al carrito
- Visualizar resumen de compra
- Cálculo automático de totales
- ViewModel reactivo con StateFlow

### 🎨 Interfaz de Usuario
- Diseño Material Design 3
- Navegación intuitiva entre pantallas
- Catálogo visual de productos
- Interfaz responsiva

---

## 🏗️ Arquitectura y Tecnologías

### Arquitectura
- **Patrón:** MVVM (Model-View-ViewModel)
- **Lenguaje:** Kotlin 100%
- **UI:** Jetpack Compose / XML Layouts

### Stack Tecnológico
- **minSdk:** 28 (Android 9.0)
- **targetSdk:** 36
- **compileSdk:** 36

### Dependencias Principales
```gradle
// Core
implementation("androidx.core:core-ktx:1.15.0")
implementation("androidx.appcompat:appcompat:1.7.0")

// UI
implementation("com.google.android.material:material:1.12.0")
implementation("androidx.constraintlayout:constraintlayout:2.2.0")

// Lifecycle & ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.7")

// Testing
testImplementation("io.mockk:mockk:1.13.8")
testImplementation("androidx.arch.core:core-testing:2.2.0")
testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
