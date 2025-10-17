# 🔐 Guía para Configurar GitHub Authentication

## Problema
GitHub ya no acepta contraseñas para operaciones Git. Necesitas usar un **Personal Access Token (PAT)** o **SSH**.

---

## 🚀 INSTALACIÓN RÁPIDA (Recomendado)

Si **NO tienes Git instalado** en tu Mac, usa este script automatizado:

```bash
cd /Users/luisquijadamunoz/AndroidStudioProjects/Panaderia
chmod +x install_git_and_setup.sh
./install_git_and_setup.sh
```

**Este script hará TODO automáticamente:**
- ✅ Instalar Git (usando Homebrew)
- ✅ Configurar tu usuario y email
- ✅ Generar clave SSH
- ✅ Configurar el repositorio
- ✅ Subir el código a GitHub en la rama `featureComienzo`

Solo tendrás que:
1. Ingresar tu email y nombre cuando te lo pida
2. Agregar la clave SSH en GitHub (el script te guiará)

---

## ✅ Solución 1: Personal Access Token (Si ya tienes Git)

1. Genera un **Personal Access Token (PAT)** en GitHub con los permisos necesarios.
2. En tu terminal, configura Git para usar tu PAT:

   ```bash
   git config --global credential.helper osxkeychain
   ```

3. Realiza operaciones Git. Cuando se te pida la contraseña, usa tu PAT.

---

## 🔑 Solución 2: SSH (Recomendado)

1. Verifica si ya tienes una clave SSH:

   ```bash
   ls -al ~/.ssh
   ```

   - Si ves archivos como `id_rsa` e `id_rsa.pub`, ya tienes una clave SSH.
   - Si no, genera una nueva clave SSH:

     ```bash
     ssh-keygen -t rsa -b 4096 -C "tu_email@example.com"
     ```

     Presiona Enter para aceptar la ubicación predeterminada y ingresa una frase de contraseña si lo deseas.

2. Agrega tu clave SSH al agente:

   ```bash
   eval "$(ssh-agent -s)"
   ssh-add -K ~/.ssh/id_rsa
   ```

3. Copia tu clave pública al portapapeles:

   ```bash
   pbcopy < ~/.ssh/id_rsa.pub
   ```

4. Agrega tu clave SSH a tu cuenta de GitHub:
   - Ve a **Configuración** > **SSH y GPG keys** > **New SSH key**.
   - Pega tu clave en el campo "Key" y dale un título descriptivo.

5. Prueba tu conexión:

   ```bash
   ssh -T git@github.com
   ```

   Deberías ver un mensaje de bienvenida.

---

## 📚 Recursos Adicionales

- [Documentación oficial de GitHub sobre autenticación](https://docs.github.com/es/authentication/keeping-your-account-and-data-secure/setting-up-a-personal-access-token)
- [Guía de instalación de Git](https://git-scm.com/book/es/v2/Empezando-Instalando-Git)

---
