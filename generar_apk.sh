#!/bin/bash

echo "📦 Generando APK de la aplicación Pastelería 1000 Sabores"
echo ""

cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia

# Verificar si Java está instalado
echo "🔍 Verificando Java..."

# Intentar encontrar Java de Android Studio
if [ -d "/Applications/Android Studio.app/Contents/jbr/Contents/Home" ]; then
    export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
    echo "✅ Usando Java de Android Studio"
elif [ -d "/Applications/Android Studio.app/Contents/jre/Contents/Home" ]; then
    export JAVA_HOME="/Applications/Android Studio.app/Contents/jre/Contents/Home"
    echo "✅ Usando Java de Android Studio (JRE)"
else
    # Intentar usar Java del sistema
    JAVA_PATH=$(which java)
    if [ -n "$JAVA_PATH" ]; then
        export JAVA_HOME=$(/usr/libexec/java_home)
        echo "✅ Usando Java del sistema"
    else
        echo ""
        echo "❌ No se encontró Java/JDK instalado"
        echo ""
        echo "📝 Soluciones:"
        echo ""
        echo "Opción 1 - Generar APK desde Android Studio (MÁS FÁCIL):"
        echo "   1. Abre el proyecto en Android Studio"
        echo "   2. Ve a: Build → Build Bundle(s) / APK(s) → Build APK(s)"
        echo "   3. Espera a que compile"
        echo "   4. Click en 'locate' cuando aparezca la notificación"
        echo "   5. El APK estará en: app/build/outputs/apk/debug/app-debug.apk"
        echo ""
        echo "Opción 2 - Instalar Java manualmente:"
        echo "   1. Descarga JDK desde: https://adoptium.net/"
        echo "   2. Descarga Temurin 11 o 17 para macOS"
        echo "   3. Instala el .pkg descargado"
        echo "   4. Vuelve a ejecutar este script"
        echo ""
        exit 1
    fi
fi

echo "📍 Java Home: $JAVA_HOME"
echo "📌 Versión de Java:"
"$JAVA_HOME/bin/java" -version 2>&1 | head -n 1
echo ""

# Dar permisos de ejecución a gradlew
chmod +x ./gradlew

# Limpiar builds anteriores
echo "🧹 Limpiando builds anteriores..."
./gradlew clean

echo ""
echo "🔨 Compilando APK (esto puede tardar 2-5 minutos)..."
echo ""
./gradlew assembleDebug

# Verificar si se generó correctamente
if [ -f "app/build/outputs/apk/debug/app-debug.apk" ]; then
    echo ""
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "✅ ¡APK GENERADO EXITOSAMENTE!"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo ""
    echo "📍 Ubicación del APK:"
    echo "   $(pwd)/app/build/outputs/apk/debug/app-debug.apk"
    echo ""
    echo "💻 Tamaño del APK:"
    APK_SIZE=$(ls -lh app/build/outputs/apk/debug/app-debug.apk | awk '{print $5}')
    echo "   $APK_SIZE"
    echo ""
    echo "📱 CÓMO INSTALAR EN TU TELÉFONO ANDROID:"
    echo ""
    echo "   1️⃣  Conecta tu teléfono por USB y copia el archivo APK"
    echo "      O envíalo por WhatsApp/Email a tu teléfono"
    echo ""
    echo "   2️⃣  En tu teléfono, abre el archivo app-debug.apk"
    echo ""
    echo "   3️⃣  Si te pide permiso, permite la instalación de"
    echo "      aplicaciones de fuentes desconocidas"
    echo ""
    echo "   4️⃣  Toca 'Instalar' y espera"
    echo ""
    echo "   5️⃣  ¡Listo! Busca 'Panaderia' en tus aplicaciones"
    echo ""
    echo "🚀 PARA ABRIR LA CARPETA DEL APK:"
    echo "   open app/build/outputs/apk/debug/"
    echo ""
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"

    # Preguntar si quiere abrir la carpeta
    echo ""
    read -p "¿Quieres abrir la carpeta del APK ahora? (s/n): " -n 1 -r
    echo ""
    if [[ $REPLY =~ ^[SsYy]$ ]]; then
        open app/build/outputs/apk/debug/
        echo "✅ Carpeta abierta en Finder"
    fi
else
    echo ""
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "❌ ERROR AL GENERAR EL APK"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo ""
    echo "📝 SOLUCIÓN ALTERNATIVA:"
    echo ""
    echo "Genera el APK desde Android Studio (más fácil):"
    echo "   1. Abre el proyecto en Android Studio"
    echo "   2. Build → Build Bundle(s) / APK(s) → Build APK(s)"
    echo "   3. Espera a que compile"
    echo "   4. El APK estará en: app/build/outputs/apk/debug/"
    echo ""
fi

