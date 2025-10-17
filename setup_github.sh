#!/bin/bash

# Script para subir el proyecto de Pastelería 1000 Sabores a GitHub
# Ejecutar desde el directorio del proyecto: bash setup_github.sh

echo "🚀 Configurando repositorio GitHub para Pastelería 1000 Sabores..."

# Navegar al directorio del proyecto
cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia

# Inicializar git si no existe
if [ ! -d ".git" ]; then
    echo "📦 Inicializando repositorio git..."
    git init
fi

# Configurar el remote
echo "🔗 Configurando remote..."
git remote remove origin 2>/dev/null
git remote add origin https://github.com/david17cor/pasteleriamilsabores.git

# Crear .gitignore si no existe
if [ ! -f ".gitignore" ]; then
    echo "📝 Creando .gitignore..."
    cat > .gitignore << 'EOF'
# Gradle files
.gradle/
build/
gradle-wrapper.jar

# Local configuration file
local.properties

# IntelliJ
*.iml
.idea/
*.ipr
*.iws

# OS
.DS_Store
Thumbs.db

# Android Studio
captures/
.externalNativeBuild
.cxx
output.json

# Keystore files
*.jks
*.keystore

# Google Services
google-services.json

# Built application files
*.apk
*.ap_
*.aab

# Files for the ART/Dalvik VM
*.dex

# Java class files
*.class

# Generated files
bin/
gen/
out/

# NDK
obj/
EOF
fi

# Agregar todos los archivos
echo "📁 Agregando archivos al staging..."
git add .

# Hacer commit inicial
echo "💾 Creando commit inicial..."
git commit -m "feat: Implementación inicial de Landing Page

- Arquitectura MVVM con Jetpack Compose
- Sistema de tema personalizado con colores de la marca
- Header con navegación y banner de aniversario
- Footer con información de contacto
- Carrusel de productos destacados
- Secciones de historia, promociones e impacto comunitario
- 6 productos de ejemplo en el repositorio
- Diseño responsive siguiendo Material Design 3

Tecnologías:
- Kotlin
- Jetpack Compose
- Material Design 3
- ViewModel & StateFlow
- Coroutines"

# Crear y cambiar a la nueva rama
echo "🌿 Creando rama featureComienzo..."
git checkout -b featureComienzo

# Subir a GitHub
echo "⬆️  Subiendo a GitHub..."
git push -u origin featureComienzo

echo "✅ ¡Proyecto subido exitosamente a GitHub!"
echo "📍 Rama: featureComienzo"
echo "🔗 URL: https://github.com/david17cor/pasteleriamilsabores.git"

