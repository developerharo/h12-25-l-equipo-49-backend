# 🚀 Guía de Ejecución - ChurnSight Backend API

## 📋 Tabla de Contenidos
1. [Requisitos Previos](#requisitos-previos)
2. [Crear Proyecto desde Spring Initializr](#-crear-proyecto-desde-spring-initializr)
3. [Clonar el Repositorio](#-clonar-el-repositorio)
4. [Ejecutar la Aplicación](#️-ejecutar-la-aplicación-via-terminal)
5. [Comandos Útiles](#-comandos-útiles)
6. [Solución de Problemas](#️-solución-de-problemas-comunes)

---

## Requisitos Previos

### 1. Software Necesario
- ✅ **Java JDK 17** o superior
- ✅ **Visual Studio Code**
- ✅ **Git** (para clonar el repositorio)

### 2. Verificar Instalación de Java
Abre una terminal y ejecuta:
```bash
java -version
```
Deberías ver algo como:
```
openjdk version "17.0.x" ...
```

Si no tienes Java instalado, descárgalo de:
- [Adoptium (recomendado)](https://adoptium.net/)
- [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)

---

## 🌱 Crear Proyecto desde Spring Initializr

### Paso 1: Ir a Spring Initializr
Abre en tu navegador: **https://start.spring.io/**

### Paso 2: Configurar el Proyecto

| Campo | Valor |
|-------|-------|
| **Project** | Maven |
| **Language** | Java |
| **Spring Boot** | 3.2.x (o la última estable) |
| **Group** | `com.churnsight` |
| **Artifact** | `demo` |
| **Name** | `churnsight` |
| **Description** | `Controlador Api Rest` |
| **Package name** | `com.churnsight.demo` |
| **Packaging** | Jar |
| **Java** | 17 |

### Paso 3: Agregar Dependencias

Click en **"ADD DEPENDENCIES"** y buscar/agregar:

| Dependencia | Para qué sirve |
|-------------|----------------|
| ✅ **Spring Web** | Crear endpoints REST |
| ✅ **Spring Boot DevTools** | Recarga automática en desarrollo |
| ✅ **Lombok** | Reducir código boilerplate |
| ✅ **Validation** | Validar datos de entrada |

![Spring Initializr](https://start.spring.io/images/spring-initializr-logo.svg)

### Paso 4: Generar y Descargar
1. Click en **"GENERATE"** (o presiona `Ctrl + Enter`)
2. Se descargará un archivo `.zip`
3. Extrae el ZIP en tu carpeta de proyectos: `C:\proyectos\`

### Paso 5: Abrir en VSCode
```bash
cd C:\proyectos\demo
code .
```

### 📸 Captura de Configuración

```
┌─────────────────────────────────────────────────────────────┐
│  spring initializr                                          │
├─────────────────────────────────────────────────────────────┤
│  Project:        ● Maven    ○ Gradle - Groovy               │
│  Language:       ● Java     ○ Kotlin    ○ Groovy            │
│  Spring Boot:    3.2.1                                      │
├─────────────────────────────────────────────────────────────┤
│  Project Metadata                                           │
│  ─────────────────                                          │
│  Group:          com.churnsight                             │
│  Artifact:       demo                                       │
│  Name:           churnsight                                 │
│  Description:    Controlador Api Rest                       │
│  Package name:   com.churnsight.demo                        │
│  Packaging:      ● Jar     ○ War                            │
│  Java:           17                                         │
├─────────────────────────────────────────────────────────────┤
│  Dependencies                                               │
│  ─────────────                                              │
│  ☑ Spring Web                                               │
│  ☑ Spring Boot DevTools                                     │
│  ☑ Lombok                                                   │
│  ☑ Validation                                               │
└─────────────────────────────────────────────────────────────┘
                    [ GENERATE ]
```

### 📁 Estructura del Proyecto Generado

```
demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── churnsight/
│   │   │           └── demo/
│   │   │               └── DemoApplication.java  ← Clase principal
│   │   └── resources/
│   │       └── application.properties            ← Configuración
│   └── test/
│       └── java/...
├── pom.xml                                       ← Dependencias Maven
├── mvnw                                          ← Maven Wrapper (Unix)
├── mvnw.cmd                                      ← Maven Wrapper (Windows)
└── .gitignore
```

### ✅ Verificar que Funciona

1. Abre la terminal en VSCode (`Ctrl + ñ` o `Ctrl + ``)
2. Ejecuta:
```bash
.\mvnw.cmd spring-boot:run
```
3. Deberías ver:
```
Started DemoApplication in X.XXX seconds
```

---

## 📁 Clonar el Repositorio

Si ya existe el proyecto en GitHub:

```bash
# Navegar a tu carpeta de proyectos
cd C:\proyectos

# Clonar el repositorio
git clone https://github.com/tu-usuario/JulietaChurnsight-bckend.git

# Entrar al proyecto
cd JulietaChurnsight-bckend
```

---

## 🖥️ Abrir en Visual Studio Code

### Opción 1: Desde la Terminal
```bash
code .
```

### Opción 2: Desde VSCode
1. Abrir VSCode
2. `File` → `Open Folder...`
3. Seleccionar la carpeta `JulietaChurnsight-bckend`

---

## ▶️ Ejecutar la Aplicación via Terminal

### Método 1: Usando Maven Wrapper (Recomendado) ⭐

El proyecto incluye Maven Wrapper, así que **NO necesitas instalar Maven**.

#### En Windows (CMD o PowerShell):
```bash
.\mvnw.cmd spring-boot:run
```

#### En Windows (Git Bash):
```bash
./mvnw spring-boot:run
```

#### En Linux/Mac:
```bash
./mvnw spring-boot:run
```

### Método 2: Compilar y Ejecutar JAR

#### Paso 1: Compilar el proyecto
```bash
# Windows CMD/PowerShell
.\mvnw.cmd clean package -DskipTests

# Windows Git Bash / Linux / Mac
./mvnw clean package -DskipTests
```

#### Paso 2: Ejecutar el JAR
```bash
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Método 3: Con Maven instalado globalmente
Si tienes Maven instalado:
```bash
mvn spring-boot:run
```

---

## ✅ Verificar que la Aplicación está Corriendo

### La aplicación estará disponible en:
```
http://localhost:8080
```

### Deberías ver en la terminal:
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v4.0.1)

... Started ChurnsightApplication in X.XXX seconds
```

---

## 🧪 Probar los Endpoints

### Endpoint de Health Check
```bash
curl http://localhost:8080/api/health
```

### Endpoint de Predicción (POST)
```bash
curl -X POST http://localhost:8080/api/predict ^
  -H "Content-Type: application/json" ^
  -d "{\"customerID\":\"TEST-001\",\"tenure\":12}"
```

### Usando archivos de prueba incluidos:
```bash
# Cliente de alto riesgo
curl -X POST http://localhost:8080/api/predict ^
  -H "Content-Type: application/json" ^
  -d @test-data/high-risk-customer.json

# Cliente de bajo riesgo
curl -X POST http://localhost:8080/api/predict ^
  -H "Content-Type: application/json" ^
  -d @test-data/low-risk-customer.json
```

---

## 🛑 Detener la Aplicación

Presiona `Ctrl + C` en la terminal donde está corriendo.

---

## 🔧 Comandos Útiles

| Comando | Descripción |
|---------|-------------|
| `.\mvnw.cmd spring-boot:run` | Ejecutar la aplicación |
| `.\mvnw.cmd clean` | Limpiar archivos compilados |
| `.\mvnw.cmd compile` | Solo compilar |
| `.\mvnw.cmd test` | Ejecutar tests |
| `.\mvnw.cmd package` | Crear el JAR |
| `.\mvnw.cmd clean package -DskipTests` | Crear JAR sin tests |

---

## ⚠️ Solución de Problemas Comunes

### Error: "JAVA_HOME not set"
```bash
# Verificar JAVA_HOME
echo %JAVA_HOME%

# Si está vacío, configurar (ejemplo):
set JAVA_HOME=C:\Program Files\Java\jdk-17
```

### Error: "Port 8080 already in use"
```bash
# Buscar qué proceso usa el puerto 8080
netstat -ano | findstr :8080

# Matar el proceso (reemplazar PID)
taskkill /PID <numero_pid> /F
```

### Error de permisos con mvnw
```bash
# Git Bash / Linux / Mac
chmod +x mvnw
```

### El proyecto no compila
```bash
# Limpiar y recompilar
.\mvnw.cmd clean install -DskipTests
```

---

## 📂 Estructura del Proyecto

```
JulietaChurnsight-bckend/
├── src/
│   └── main/
│       ├── java/com/churnsight/
│       │   ├── config/         # Configuraciones
│       │   ├── controller/     # Endpoints REST
│       │   ├── demo/           # Clase principal
│       │   └── dto/            # Objetos de transferencia
│       └── resources/
│           └── application.properties
├── test-data/                  # Datos de prueba JSON
├── pom.xml                     # Dependencias Maven
├── mvnw.cmd                    # Maven Wrapper (Windows)
└── mvnw                        # Maven Wrapper (Unix)
```

---

## 📋 Checklist de Ejecución

- [ ] Java 17+ instalado y verificado
- [ ] Repositorio clonado
- [ ] Proyecto abierto en VSCode
- [ ] Terminal abierta en la carpeta del proyecto
- [ ] Ejecutar `.\mvnw.cmd spring-boot:run`
- [ ] Verificar mensaje "Started ChurnsightApplication"
- [ ] Probar endpoint con curl o navegador

---

## 📞 ¿Necesitas Ayuda?

Si tienes problemas:
1. Revisa la sección de **Solución de Problemas**
2. Verifica que Java esté instalado correctamente
3. Asegúrate de estar en la carpeta correcta del proyecto
4. Consulta la documentación adicional en los archivos `.md` del proyecto
