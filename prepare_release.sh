#!/bin/bash

# Script para preparar el Release en GitHub
# Pastelería 1000 Sabores v1.0.0

set -e

echo "🎂 Preparando Release v1.0.0 - Pastelería 1000 Sabores"
echo ""

PROJECT_ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$PROJECT_ROOT"

# 1. Verificar que estamos en la rama correcta
CURRENT_BRANCH=$(git branch --show-current)
echo "📍 Rama actual: $CURRENT_BRANCH"
echo ""

# 2. Verificar estado de Git
if [[ -n $(git status --porcelain) ]]; then
    echo "⚠️  Hay cambios sin commitear. Debes hacer commit primero."
    git status --short
    exit 1
fi

echo "✅ Repositorio limpio"
echo ""

# 3. Compilar APK Debug
echo "🔨 Compilando APK Debug..."
./gradlew clean assembleDebug --no-daemon

if [ $? -eq 0 ]; then
    echo "✅ APK compilado exitosamente"
else
    echo "❌ Error al compilar APK"
    exit 1
fi

# 4. Verificar que el APK existe
APK_PATH="app/build/outputs/apk/debug/app-debug.apk"
if [ -f "$APK_PATH" ]; then
    APK_SIZE=$(ls -lh "$APK_PATH" | awk '{print $5}')
    echo "📦 APK generado: $APK_PATH ($APK_SIZE)"
else
    echo "❌ No se encontró el APK en $APK_PATH"
    exit 1
fi

echo ""
echo "✨ Preparación completada!"
echo ""
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "📋 PASOS PARA CREAR EL RELEASE EN GITHUB"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""
echo "1️⃣  Crear un Tag y Subirlo"
echo "   git tag -a v1.0.0 -m \"Release v1.0.0 - Primera versión oficial\""
echo "   git push origin v1.0.0"
echo ""
echo "2️⃣  Ir a GitHub"
echo "   https://github.com/david17cor/pasteleriamilsabores/releases"
echo ""
echo "3️⃣  Hacer clic en 'Draft a new release'"
echo ""
echo "4️⃣  Configurar el Release:"
echo "   - Tag: v1.0.0"
echo "   - Title: v1.0.0 - Pastelería 1000 Sabores 🎂"
echo "   - Description: Copiar desde RELEASE_v1.0.0.md"
echo ""
echo "5️⃣  Adjuntar el APK:"
echo "   - Arrastra: $APK_PATH"
echo "   - O usa el botón 'Attach binaries'"
echo ""
echo "6️⃣  Publicar:"
echo "   - Marca 'Set as the latest release'"
echo "   - Click 'Publish release'"
echo ""
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""
echo "📄 Texto del release disponible en:"
echo "   RELEASE_v1.0.0.md"
echo ""
echo "📦 APK listo en:"
echo "   $APK_PATH"
echo ""
echo "🚀 ¡Todo listo para crear el release!"
echo ""

