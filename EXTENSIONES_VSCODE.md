# 🔧 Extensiones Recomendadas para VSCode

## Para Testing de APIs

### 1. ⚡ Thunder Client
**ID**: `rangav.vscode-thunder-client`

**Instalación**:
```bash
code --install-extension rangav.vscode-thunder-client
```

**Características**:
- ✅ Interfaz limpia y rápida
- ✅ Colecciones y environments
- ✅ Se guarda en `.vscode/thunder-client/`
- ✅ Versionable en Git
- ✅ No requiere cuenta

**Uso**:
1. Click en el ícono de rayo (⚡) en la barra lateral
2. "New Request"
3. Configurar método, URL, body
4. "Send"

---

### 2. 📡 REST Client
**ID**: `humao.rest-client`

**Instalación**:
```bash
code --install-extension humao.rest-client
```

**Características**:
- ✅ Todo como código en archivos `.http`
- ✅ Variables con `@nombre = valor`
- ✅ Múltiples requests en un archivo
- ✅ Fácil de compartir

**Uso**:
1. Crear archivo `api-tests.http`
2. Escribir requests en formato HTTP
3. Click en "Send Request" sobre cada petición
4. Atajo: `Ctrl + Alt + R`

**Ejemplo**:
```http
### Health Check
GET http://localhost:8080/api/v1/health

###

### Predict
POST http://localhost:8080/api/v1/predict
Content-Type: application/json

{
  "customerID": "TEST-001",
  "tenure": 3
}
```

---

## Para Desarrollo Spring Boot

### 3. 🍃 Spring Boot Extension Pack
**ID**: `pivotal.vscode-boot-dev-pack`

**Instalación**:
```bash
code --install-extension pivotal.vscode-boot-dev-pack
```

**Incluye**:
- Spring Boot Tools
- Spring Initializr
- Spring Boot Dashboard

**Características**:
- ✅ Autocompletado para `application.properties`
- ✅ Navegación a beans y dependencias
- ✅ Dashboard para ver apps corriendo
- ✅ Live information de la app

---

### 4. ☕ Extension Pack for Java
**ID**: `vscjava.vscode-java-pack`

**Instalación**:
```bash
code --install-extension vscjava.vscode-java-pack
```

**Incluye**:
- Language Support for Java
- Debugger for Java
- Test Runner for Java
- Maven for Java
- Project Manager for Java

**Características**:
- ✅ IntelliSense para Java
- ✅ Debugging integrado
- ✅ Gestión de Maven/Gradle
- ✅ Refactoring

---

## Para JSON y Formateo

### 5. 🎨 Prettier - Code formatter
**ID**: `esbenp.prettier-vscode`

**Instalación**:
```bash
code --install-extension esbenp.prettier-vscode
```

**Características**:
- ✅ Formateo automático de JSON
- ✅ También formatea HTML, CSS, JS
- ✅ Configuración por proyecto

---

### 6. 🔍 JSON Tools
**ID**: `eriklynd.json-tools`

**Instalación**:
```bash
code --install-extension eriklynd.json-tools
```

**Características**:
- ✅ Pretty print JSON
- ✅ Minify JSON
- ✅ Escapar/Unescapar strings
- ✅ Comparar JSON

---

## Para Git

### 7. 🌲 GitLens
**ID**: `eamodio.gitlens`

**Instalación**:
```bash
code --install-extension eamodio.gitlens
```

**Características**:
- ✅ Ver quién modificó cada línea
- ✅ Historial de commits por archivo
- ✅ Comparar branches
- ✅ Blame annotations

---

## Para Markdown

### 8. 📝 Markdown All in One
**ID**: `yzhang.markdown-all-in-one`

**Instalación**:
```bash
code --install-extension yzhang.markdown-all-in-one
```

**Características**:
- ✅ Preview en tiempo real
- ✅ Atajos de teclado
- ✅ Auto-completado
- ✅ Tabla de contenidos automática

---

## Configuración Recomendada

### settings.json
Agregar a `.vscode/settings.json`:

```json
{
  // Thunder Client
  "thunder-client.saveToWorkspace": true,
  "thunder-client.workspaceRelativePath": ".vscode/thunder-client",
  
  // REST Client
  "rest-client.enableTelemetry": false,
  "rest-client.timeoutinmilliseconds": 30000,
  
  // Java
  "java.configuration.updateBuildConfiguration": "automatic",
  "java.compile.nullAnalysis.mode": "automatic",
  
  // Spring Boot
  "spring-boot.ls.java.home": "${env:JAVA_HOME}",
  
  // Formateo
  "[java]": {
    "editor.defaultFormatter": "redhat.java",
    "editor.formatOnSave": true
  },
  "[json]": {
    "editor.defaultFormatter": "esbenp.prettier-vscode",
    "editor.formatOnSave": true
  }
}
```

---

## Extensiones para este Proyecto

### Archivo: `.vscode/extensions.json`
Recomendaciones para el equipo:

```json
{
  "recommendations": [
    "rangav.vscode-thunder-client",
    "humao.rest-client",
    "pivotal.vscode-boot-dev-pack",
    "vscjava.vscode-java-pack",
    "esbenp.prettier-vscode",
    "eamodio.gitlens"
  ]
}
```

---

## 🚀 Instalación Rápida de Todas

```bash
# Copiar y pegar en terminal:
code --install-extension rangav.vscode-thunder-client && \
code --install-extension humao.rest-client && \
code --install-extension pivotal.vscode-boot-dev-pack && \
code --install-extension vscjava.vscode-java-pack && \
code --install-extension esbenp.prettier-vscode && \
code --install-extension eamodio.gitlens && \
echo "✅ Todas las extensiones instaladas!"
```

---

## 📊 Comparación Rápida

| Extensión | Uso Principal | Peso | Recomendado |
|-----------|---------------|------|-------------|
| Thunder Client | API Testing | Ligero | ⭐⭐⭐⭐⭐ |
| REST Client | API Testing (código) | Muy ligero | ⭐⭐⭐⭐⭐ |
| Spring Boot Pack | Desarrollo Spring | Medio | ⭐⭐⭐⭐⭐ |
| Java Pack | Desarrollo Java | Pesado | ⭐⭐⭐⭐⭐ |
| Prettier | Formateo | Ligero | ⭐⭐⭐⭐ |
| GitLens | Control de versiones | Medio | ⭐⭐⭐⭐ |

---

## 💡 Tips

1. **Thunder Client** es perfecto para desarrollo diario
2. **REST Client** es mejor para documentar tests en el repo
3. **Spring Boot Dashboard** te muestra el estado de tu app en tiempo real
4. **GitLens** es útil para revisar cambios históricos
5. Reinicia VSCode después de instalar extensiones

---

## 🎯 Para tu Proyecto ChurnInsight

**Extensiones Esenciales** (instalar YA):
- ✅ Thunder Client o REST Client (al menos una)
- ✅ Spring Boot Extension Pack
- ✅ Extension Pack for Java

**Extensiones Opcionales** (nice to have):
- ⭐ Prettier
- ⭐ GitLens
- ⭐ JSON Tools

---

¿Necesitas ayuda configurando alguna extensión? 🚀
