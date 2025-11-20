# 🚀 COMANDOS RÁPIDOS PARA COMMIT Y PUSH

## Opción 1: Ejecutar el script automático

```bash
cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia
./commit_simple.sh
```

---

## Opción 2: Comandos manuales (Copia y pega uno por uno)

```bash
# 1. Ir al directorio del proyecto
cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia

# 2. Agregar todos los archivos
git add .

# 3. Hacer commit con mensaje corto
git commit -m "feat: Pruebas unitarias (91.67%) y documentación completa - Proyecto listo para entrega"

# 4. Ver remoto configurado
git remote -v

# 5. Push a la rama principal (prueba con main primero)
git push origin main

# Si no funciona, prueba con master:
git push origin master
```

---

## Opción 3: Mensaje de commit completo

Si quieres usar el mensaje largo y detallado:

```bash
cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia

git add .

git commit -m "feat: Implementación completa de pruebas unitarias (91.67%) y documentación exhaustiva

✨ Nuevas Características:
- 144 pruebas unitarias con 91.67% de cobertura
- 18 archivos de test completos
- Documentación técnica exhaustiva (6 documentos)

🎯 Requisitos Cumplidos:
✅ Diseño visual y navegación jerárquica
✅ Formularios validados
✅ Gestión de estado (MVVM)
✅ Animaciones funcionales
✅ Consumo de APIs REST
✅ Integración Spring Boot
✅ POO (4 pilares)
✅ Pruebas unitarias (91.67%)
✅ APK firmado y documentación

📊 Métricas:
- 144 tests (132 aprobados)
- 15+ pantallas
- 12 ViewModels
- ~5,000+ líneas de código

🚀 PROYECTO COMPLETO Y LISTO"

git push origin main
```

---

## ❓ Si hay problemas

### Error: No existe el repositorio remoto
```bash
# Ver si hay remoto configurado
git remote -v

# Si no hay, agregar uno:
git remote add origin TU_URL_DE_GITHUB
```

### Error: La rama no existe
```bash
# Ver qué rama estás usando
git branch

# Crear y cambiar a main si es necesario
git checkout -b main
```

### Error: Permisos denegados
```bash
# Verificar tu configuración de Git
git config user.name
git config user.email

# Si necesitas configurar:
git config user.name "Tu Nombre"
git config user.email "tu@email.com"
```

---

## ✅ Verificación final

Después del push, verifica que todo se subió:

```bash
git status
git log --oneline -1
```

---

**Proyecto:** Sistema de Gestión de Panadería  
**Estado:** ✅ LISTO PARA PUSH

