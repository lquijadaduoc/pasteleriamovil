#!/bin/bash

echo "🔍 DIAGNÓSTICO DE JAVA EN TU SISTEMA"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""

# Verificar Java en diferentes ubicaciones
echo "1️⃣  Buscando Java de Android Studio..."
if [ -d "/Applications/Android Studio.app/Contents/jbr/Contents/Home" ]; then
    echo "   ✅ ENCONTRADO en: /Applications/Android Studio.app/Contents/jbr/Contents/Home"
    JAVA_HOME_AS="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
    echo "   Versión:"
    "$JAVA_HOME_AS/bin/java" -version 2>&1 | head -n 3 | sed 's/^/      /'
elif [ -d "/Applications/Android Studio.app/Contents/jre/Contents/Home" ]; then
    echo "   ✅ ENCONTRADO en: /Applications/Android Studio.app/Contents/jre/Contents/Home"
    JAVA_HOME_AS="/Applications/Android Studio.app/Contents/jre/Contents/Home"
    echo "   Versión:"
    "$JAVA_HOME_AS/bin/java" -version 2>&1 | head -n 3 | sed 's/^/      /'
else
    echo "   ❌ NO encontrado en Android Studio"
    JAVA_HOME_AS=""
fi

echo ""
echo "2️⃣  Buscando Java del sistema (con which java)..."
JAVA_WHICH=$(which java 2>/dev/null)
if [ -n "$JAVA_WHICH" ]; then
    echo "   ✅ ENCONTRADO en: $JAVA_WHICH"
    echo "   Versión:"
    java -version 2>&1 | head -n 3 | sed 's/^/      /'
else
    echo "   ❌ NO encontrado en PATH del sistema"
fi

echo ""
echo "3️⃣  Buscando Java con /usr/libexec/java_home..."
JAVA_HOME_CMD=$(/usr/libexec/java_home 2>/dev/null)
if [ -n "$JAVA_HOME_CMD" ]; then
    echo "   ✅ ENCONTRADO en: $JAVA_HOME_CMD"
    echo "   Versión:"
    "$JAVA_HOME_CMD/bin/java" -version 2>&1 | head -n 3 | sed 's/^/      /'
else
    echo "   ❌ NO encontrado con java_home"
fi

echo ""
echo "4️⃣  Verificando si Android Studio está instalado..."
if [ -d "/Applications/Android Studio.app" ]; then
    echo "   ✅ Android Studio está instalado"
else
    echo "   ❌ Android Studio NO está instalado en /Applications/"
fi

echo ""
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "📊 RESUMEN:"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"

# Determinar el mejor Java disponible
BEST_JAVA=""
if [ -n "$JAVA_HOME_AS" ]; then
    BEST_JAVA="$JAVA_HOME_AS"
    echo "✅ Mejor opción: Java de Android Studio"
elif [ -n "$JAVA_HOME_CMD" ]; then
    BEST_JAVA="$JAVA_HOME_CMD"
    echo "✅ Mejor opción: Java del sistema"
elif [ -n "$JAVA_WHICH" ]; then
    BEST_JAVA=$(dirname $(dirname $JAVA_WHICH))
    echo "✅ Mejor opción: Java encontrado en PATH"
else
    echo "❌ NO SE ENCONTRÓ JAVA EN TU SISTEMA"
    echo ""
    echo "📝 RECOMENDACIÓN:"
    echo ""
    echo "La forma MÁS FÁCIL de generar el APK es:"
    echo ""
    echo "1️⃣  Abre Android Studio"
    echo "2️⃣  Abre tu proyecto de Pastelería"
    echo "3️⃣  Ve al menú: Build → Build Bundle(s) / APK(s) → Build APK(s)"
    echo "4️⃣  Espera 2-5 minutos a que compile"
    echo "5️⃣  Cuando termine, click en 'locate' en la notificación"
    echo "6️⃣  Copia el archivo app-debug.apk a tu teléfono"
    echo ""
    echo "Si prefieres usar el script, necesitas instalar Java:"
    echo ""
    echo "Opción A - Instalar JDK manualmente:"
    echo "   • Descarga: https://adoptium.net/temurin/releases/"
    echo "   • Elige: macOS, JDK 11 o 17, aarch64 (Apple Silicon) o x64 (Intel)"
    echo "   • Instala el .pkg descargado"
    echo ""
    echo "Opción B - Con Homebrew (si lo tienes):"
    echo "   brew install openjdk@11"
    echo ""
    exit 1
fi

if [ -n "$BEST_JAVA" ]; then
    echo ""
    echo "📍 JAVA_HOME que se usará:"
    echo "   $BEST_JAVA"
    echo ""
    echo "✅ Tu sistema SÍ tiene Java instalado"
    echo ""
    echo "🚀 PUEDES GENERAR EL APK CON:"
    echo "   ./generar_apk.sh"
    echo ""
    echo "O desde Android Studio:"
    echo "   Build → Build Bundle(s) / APK(s) → Build APK(s)"
fi

echo ""
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"

