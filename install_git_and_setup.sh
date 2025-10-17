#!/bin/bash

# Script para instalar Git y configurar GitHub con SSH
# Ejecutar: bash install_git_and_setup.sh

echo "🔧 Instalación y configuración de Git para macOS"
echo "================================================"
echo ""

# Verificar si Git ya está instalado
if command -v git &> /dev/null; then
    echo "✅ Git ya está instalado:"
    git --version
    echo ""
else
    echo "📦 Git no está instalado. Procediendo con la instalación..."
    echo ""

    # Verificar si Homebrew está instalado
    if ! command -v brew &> /dev/null; then
        echo "🍺 Instalando Homebrew primero..."
        /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

        # Agregar Homebrew al PATH (para Mac M1/M2)
        if [[ $(uname -m) == 'arm64' ]]; then
            echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zprofile
            eval "$(/opt/homebrew/bin/brew shellenv)"
        fi
    else
        echo "✅ Homebrew ya está instalado"
    fi

    echo ""
    echo "📥 Instalando Git..."
    brew install git

    echo ""
    echo "✅ Git instalado exitosamente:"
    git --version
fi

echo ""
echo "⚙️  Configurando Git..."
echo ""

# Solicitar información del usuario
read -p "📧 Ingresa tu email de GitHub: " user_email
read -p "👤 Ingresa tu nombre completo: " user_name

# Configurar Git
git config --global user.email "$user_email"
git config --global user.name "$user_name"

echo ""
echo "✅ Git configurado:"
echo "   Email: $(git config --global user.email)"
echo "   Nombre: $(git config --global user.name)"

echo ""
echo "🔑 Configurando SSH para GitHub..."
echo ""

# Verificar si ya existe una clave SSH
if [ -f ~/.ssh/id_ed25519.pub ] || [ -f ~/.ssh/id_rsa.pub ]; then
    echo "⚠️  Ya tienes claves SSH existentes:"
    ls -la ~/.ssh/*.pub 2>/dev/null
    echo ""
    read -p "¿Deseas crear una nueva clave SSH? (s/n): " create_new

    if [[ $create_new != "s" && $create_new != "S" ]]; then
        echo "✅ Usando clave SSH existente"
        if [ -f ~/.ssh/id_ed25519.pub ]; then
            ssh_key=$(cat ~/.ssh/id_ed25519.pub)
        else
            ssh_key=$(cat ~/.ssh/id_rsa.pub)
        fi
    else
        echo "🔐 Generando nueva clave SSH..."
        ssh-keygen -t ed25519 -C "$user_email" -f ~/.ssh/id_ed25519_panaderia
        ssh_key=$(cat ~/.ssh/id_ed25519_panaderia.pub)
    fi
else
    echo "🔐 Generando clave SSH..."
    ssh-keygen -t ed25519 -C "$user_email" -N "" -f ~/.ssh/id_ed25519

    # Iniciar ssh-agent y agregar la clave
    eval "$(ssh-agent -s)"
    ssh-add ~/.ssh/id_ed25519

    ssh_key=$(cat ~/.ssh/id_ed25519.pub)
fi

echo ""
echo "✅ Clave SSH generada/encontrada:"
echo ""
echo "─────────────────────────────────────────────────────"
echo "$ssh_key"
echo "─────────────────────────────────────────────────────"
echo ""

# Copiar la clave al clipboard
echo "$ssh_key" | pbcopy
echo "📋 ¡Clave SSH copiada al portapapeles!"

echo ""
echo "🌐 SIGUIENTE PASO - Agregar la clave SSH a GitHub:"
echo ""
echo "1. Abre este link: https://github.com/settings/ssh/new"
echo "2. En 'Title' escribe: Mac Mini - Panaderia $(date +%Y)"
echo "3. En 'Key' presiona Cmd+V para pegar la clave (ya está en el portapapeles)"
echo "4. Click en 'Add SSH key'"
echo ""
read -p "Presiona ENTER cuando hayas agregado la clave en GitHub..."

echo ""
echo "🧪 Probando conexión SSH con GitHub..."
ssh -T git@github.com 2>&1 | grep -q "successfully authenticated" && echo "✅ Conexión SSH exitosa!" || echo "⚠️  Verifica que hayas agregado la clave correctamente en GitHub"

echo ""
echo "📁 Configurando el repositorio de Panadería..."
echo ""

cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia

# Inicializar git si es necesario
if [ ! -d ".git" ]; then
    git init
    echo "✅ Repositorio Git inicializado"
fi

# Configurar el remote con SSH
git remote remove origin 2>/dev/null
git remote add origin git@github.com:david17cor/pasteleriamilsabores.git
echo "✅ Remote configurado con SSH"

# Verificar si hay archivos para commitear
if [ -z "$(git status --porcelain)" ]; then
    echo "⚠️  No hay cambios para commitear"
else
    echo "📁 Agregando archivos..."
    git add .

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
fi

# Crear y cambiar a la rama featureComienzo
if git show-ref --verify --quiet refs/heads/featureComienzo; then
    echo "✅ Cambiando a rama featureComienzo"
    git checkout featureComienzo
else
    echo "🌿 Creando rama featureComienzo..."
    git checkout -b featureComienzo
fi

echo ""
echo "⬆️  Subiendo a GitHub..."
if git push -u origin featureComienzo; then
    echo ""
    echo "🎉 ¡ÉXITO! Proyecto subido a GitHub"
    echo "📍 Rama: featureComienzo"
    echo "🔗 URL: https://github.com/david17cor/pasteleriamilsabores"
    echo ""
    echo "✅ Todo está listo para continuar desarrollando!"
else
    echo ""
    echo "❌ Error al subir. Verifica:"
    echo "   - Que hayas agregado la clave SSH en GitHub"
    echo "   - Que tengas permisos en el repositorio"
    echo "   - Prueba ejecutar: ssh -T git@github.com"
fi

echo ""
echo "📝 Comandos útiles para el futuro:"
echo "   git status          # Ver estado de cambios"
echo "   git add .           # Agregar todos los cambios"
echo "   git commit -m 'mensaje'  # Crear commit"
echo "   git push            # Subir cambios"
echo ""

