# 🚀 Guía Rápida - Subir Proyecto a GitHub

## Paso 1: Ejecutar el script de instalación

Abre la **Terminal** de tu Mac y ejecuta:

```bash
cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia
chmod +x install_git_and_setup.sh
./install_git_and_setup.sh
```

## Paso 2: Sigue las instrucciones

El script te pedirá:

1. **Tu email de GitHub** (ejemplo: tu-email@ejemplo.com)
2. **Tu nombre completo** (ejemplo: Luis Quijada)
3. **Esperar** mientras genera la clave SSH
4. **Agregar la clave en GitHub**:
   - El script abrirá el link: https://github.com/settings/ssh/new
   - La clave ya estará copiada en tu portapapeles
   - Solo pega (Cmd+V) en el campo "Key"
   - Dale un título como: "Mac Mini - Panaderia"
   - Click en "Add SSH key"
5. **Presionar ENTER** para continuar

¡Y listo! El proyecto se subirá automáticamente a GitHub en la rama `featureComienzo`.

---

## ¿Qué hace el script?

✅ **Instala Git** (si no lo tienes)  
✅ **Instala Homebrew** (si no lo tienes)  
✅ **Configura tu identidad** en Git  
✅ **Genera claves SSH** (para autenticación sin contraseña)  
✅ **Configura el repositorio** correctamente  
✅ **Crea la rama** `featureComienzo`  
✅ **Sube todo el código** a GitHub  

---

## Comandos para el futuro

Una vez configurado, para futuros cambios solo necesitas:

```bash
# 1. Agregar cambios
git add .

# 2. Hacer commit
git commit -m "descripción de tus cambios"

# 3. Subir a GitHub
git push
```

---

## ¿Problemas?

Si algo falla, revisa el archivo `GITHUB_SETUP.md` para soluciones alternativas.

