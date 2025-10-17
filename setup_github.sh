#!/bin/bash

# Script para subir el proyecto de Pastelería 1000 Sabores a GitHub
# Ejecutar desde el directorio del proyecto: bash setup_github.sh

echo "🚀 Configurando repositorio GitHub para Pastelería 1000 Sabores..."

# Navegar al directorio del proyecto
cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia

# Verificar si git está inicializado
if [ ! -d ".git" ]; then
    echo "📦 Inicializando repositorio git..."
    git init
else
    echo "✓ Repositorio git ya inicializado"
fi

# Configurar el remote
echo "🔗 Configurando remote..."
git remote remove origin 2>/dev/null
git remote add origin https://github.com/david17cor/pasteleriamilsabores.git

# Verificar si hay cambios para commitear
if git diff-index --quiet HEAD -- 2>/dev/null; then
    echo "⚠️  No hay cambios nuevos para commitear"

    # Verificar si la rama existe
    if git show-ref --verify --quiet refs/heads/featureComienzo; then
        echo "✓ La rama featureComienzo ya existe"
        git checkout featureComienzo
    else
        echo "🌿 Creando rama featureComienzo..."
        git checkout -b featureComienzo
    fi
else
    # Agregar todos los archivos
    echo "📁 Agregando archivos al staging..."
    git add .

    # Hacer commit inicial
    echo "💾 Creando commit..."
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
    if git show-ref --verify --quiet refs/heads/featureComienzo; then
        echo "✓ Cambiando a rama featureComienzo existente"
        git checkout featureComienzo
    else
        echo "🌿 Creando rama featureComienzo..."
        git checkout -b featureComienzo
    fi
fi

# Subir a GitHub
echo ""
echo "⬆️  Subiendo a GitHub..."
echo "⚠️  IMPORTANTE: Usa tu Personal Access Token como contraseña"
echo ""

if git push -u origin featureComienzo; then
    echo ""
    echo "✅ ¡Proyecto subido exitosamente a GitHub!"
    echo "📍 Rama: featureComienzo"
    echo "🔗 URL: https://github.com/david17cor/pasteleriamilsabores.git"
else
    echo ""
    echo "❌ Error al subir a GitHub"
    echo ""
    echo "📝 Para solucionar el problema de autenticación:"
    echo "1. Ve a https://github.com/settings/tokens"
    echo "2. Click en 'Generate new token' → 'Generate new token (classic)'"
    echo "3. Dale un nombre: 'Panaderia-App'"
    echo "4. Selecciona el scope 'repo' (marca toda la sección)"
    echo "5. Click en 'Generate token'"
    echo "6. COPIA el token generado (solo se muestra una vez)"
    echo "7. Ejecuta de nuevo este script y usa el token como contraseña"
    echo ""
    echo "O usa SSH:"
    echo "git remote set-url origin git@github.com:david17cor/pasteleriamilsabores.git"
    exit 1
fi
