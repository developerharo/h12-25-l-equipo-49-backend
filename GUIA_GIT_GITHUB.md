# 🚀 Guía Rápida: Git y GitHub

## 📤 Subir Cambios a GitHub

### Flujo Básico (3 pasos):

```bash
# 1️⃣ Agregar archivos al "staging"
git add .

# 2️⃣ Hacer "commit" (guardar con mensaje)
git commit -m "Descripción de los cambios"

# 3️⃣ Subir a GitHub
git push origin main
```

---

## 🔍 Comandos Útiles

### Ver Estado Actual
```bash
# Ver qué archivos cambiaron
git status

# Ver diferencias en detalle
git diff
```

### Agregar Archivos
```bash
# Agregar TODO
git add .

# Agregar un archivo específico
git add archivo.java

# Agregar una carpeta
git add src/main/java/

# Agregar múltiples archivos
git add archivo1.java archivo2.java carpeta/
```

### Hacer Commit
```bash
# Commit simple
git commit -m "Mensaje corto"

# Commit con mensaje detallado
git commit -m "Título del commit

- Detalle 1
- Detalle 2
- Detalle 3"
```

### Subir y Bajar Cambios
```bash
# Subir cambios a GitHub
git push origin main

# Bajar cambios de GitHub
git pull origin main

# Ver commits remotos sin descargar
git fetch
```

---

## 📥 Descargar el Proyecto a tu PC Local

### Opción 1: Clonar desde Cero

```bash
# Abrir terminal en tu computadora local
# Navegar a la carpeta donde quieres el proyecto
cd ~/Documents/Proyectos

# Clonar el repositorio
git clone https://github.com/H12-25-L-Equipo-49/JulietaChurnsight-bckend.git

# Entrar al proyecto
cd JulietaChurnsight-bckend
```

### Opción 2: Descargar ZIP desde GitHub

1. Ve a: https://github.com/H12-25-L-Equipo-49/JulietaChurnsight-bckend
2. Click en el botón verde **"Code"**
3. Click en **"Download ZIP"**
4. Descomprimir en tu computadora

⚠️ **Nota**: Con ZIP no tendrás el historial de Git

---

## 🔄 Sincronizar Cambios

### Trabajando en Dev Container (Actual):

```bash
# 1. Hacer cambios en VSCode (Dev Container)
# 2. Guardar archivos (Ctrl+S)
# 3. Subir a GitHub
git add .
git commit -m "Descripción"
git push origin main
```

### Trabajando en Local (Tu PC):

```bash
# 1. Bajar últimos cambios de GitHub
git pull origin main

# 2. Hacer cambios localmente
# 3. Guardar y subir
git add .
git commit -m "Descripción"
git push origin main
```

---

## 🌿 Trabajar con Branches (Ramas)

### Crear Nueva Rama
```bash
# Crear y cambiar a nueva rama
git checkout -b nombre-rama

# Ejemplo: rama para Semana 2
git checkout -b semana2-validaciones
```

### Cambiar entre Ramas
```bash
# Ver ramas disponibles
git branch

# Cambiar a una rama
git checkout main
git checkout semana2-validaciones
```

### Subir Rama a GitHub
```bash
# Subir nueva rama
git push origin nombre-rama

# Ejemplo
git push origin semana2-validaciones
```

### Fusionar Ramas (Merge)
```bash
# Estar en la rama destino (main)
git checkout main

# Fusionar otra rama
git merge semana2-validaciones

# Subir cambios
git push origin main
```

---

## 🎯 Workflow Recomendado para tu Proyecto

### Desarrollo Diario:

```bash
# Al empezar el día
git pull origin main

# Hacer cambios...
# ... programar, editar archivos ...

# Guardar progreso (cada 1-2 horas)
git add .
git commit -m "feat: Descripción de lo hecho"
git push origin main
```

### Para Nuevas Features (Semana 2, 3, etc):

```bash
# Crear rama para la semana
git checkout -b semana2-validaciones

# Trabajar en la rama...
git add .
git commit -m "feat: Agregar validaciones a DTOs"
git push origin semana2-validaciones

# Cuando esté listo, fusionar a main
git checkout main
git merge semana2-validaciones
git push origin main
```

---

## 📝 Buenas Prácticas de Commit

### Formato del Mensaje:

```
tipo: Descripción corta (50 caracteres max)

- Detalle 1
- Detalle 2
- Detalle 3
```

### Tipos Comunes:

- `feat:` - Nueva funcionalidad
- `fix:` - Corrección de bug
- `docs:` - Documentación
- `style:` - Formato, punto y coma faltante, etc
- `refactor:` - Refactorización de código
- `test:` - Agregar tests
- `chore:` - Actualizar dependencias, configuración

### Ejemplos:

```bash
git commit -m "feat: Agregar endpoint POST /predict"

git commit -m "fix: Corregir cálculo de probabilidad en ChurnService"

git commit -m "docs: Actualizar README con instrucciones de instalación"

git commit -m "test: Agregar casos de prueba para validaciones"
```

---

## ⚠️ Comandos de Emergencia

### Deshacer Cambios (No Committed)
```bash
# Deshacer cambios en un archivo
git checkout -- archivo.java

# Deshacer TODOS los cambios
git reset --hard
```

### Deshacer Último Commit (No Pushed)
```bash
# Mantener cambios
git reset --soft HEAD~1

# Eliminar cambios
git reset --hard HEAD~1
```

### Ver Historial
```bash
# Ver commits
git log

# Ver commits resumidos
git log --oneline

# Ver últimos 5 commits
git log -n 5

# Ver cambios con gráfico
git log --graph --oneline
```

---

## 🔐 Configuración Inicial (Solo Primera Vez)

```bash
# Configurar nombre
git config --global user.name "Tu Nombre"

# Configurar email
git config --global user.email "tu@email.com"

# Verificar configuración
git config --list
```

---

## 📊 Estado Actual de tu Proyecto

✅ **Commit realizado**: `5f59c67`  
✅ **Subido a GitHub**: ✓  
✅ **Archivos agregados**: 11 archivos (2,229 líneas)  
✅ **Rama**: `main`

### Para ver tu código en GitHub:
🔗 https://github.com/H12-25-L-Equipo-49/JulietaChurnsight-bckend

---

## 💡 Tips Importantes

1. **Commits frecuentes**: Haz commit cada vez que completes algo funcional
2. **Mensajes claros**: Describe QUÉ cambió y POR QUÉ
3. **Pull antes de Push**: Siempre haz `git pull` antes de `git push`
4. **No subas archivos grandes**: Evita subir `target/`, `node_modules/`, etc.
5. **.gitignore**: Ya está configurado para ignorar archivos innecesarios

---

## 🚨 Errores Comunes

### "fatal: not a git repository"
```bash
# Inicializar repositorio
git init
```

### "Permission denied"
```bash
# Configurar credenciales
git config credential.helper store
git push
# Te pedirá usuario y token
```

### "Conflict (merge)"
```bash
# Resolver conflictos manualmente
# Editar archivos con conflictos
git add .
git commit -m "Resolver conflictos"
```

---

## 📁 Estructura Recomendada

```
JulietaChurnsight-bckend/
├── .git/                    ← Historial de Git (NO tocar)
├── .gitignore              ← Qué NO subir a GitHub
├── README.md               ← Documentación principal
├── GUIA_TESTING_API.md     ← Guías adicionales
├── api-tests.http          ← Tests (versionado)
├── src/                    ← Código fuente (versionado)
└── target/                 ← Build (NO versionado)
```

---

## 🎓 Recursos para Aprender Más

- **Git básico**: https://git-scm.com/book/es/v2
- **GitHub Flow**: https://guides.github.com/introduction/flow/
- **Visualizador Git**: https://git-school.github.io/visualizing-git/

---

¿Necesitas ayuda con algún comando específico? 🚀
