# 🧪 Guía de Testing de la API ChurnInsight
## Cómo probar tu API REST con diferentes herramientas

---

## 📋 Tabla de Contenidos
1. [Postman Desktop](#1-postman-desktop)
2. [Insomnia](#2-insomnia)
3. [Thunder Client (Extensión VSCode)](#3-thunder-client-extensión-vscode)
4. [REST Client (Extensión VSCode)](#4-rest-client-extensión-vscode)
5. [Curl desde Terminal](#5-curl-desde-terminal)
6. [Casos de Prueba Recomendados](#6-casos-de-prueba-recomendados)

---

## 1. 🚀 Postman Desktop

### Instalación:
```bash
# Ubuntu/Debian
sudo snap install postman

# O descarga desde: https://www.postman.com/downloads/
```

### Paso a Paso:

#### 📝 Crear una Colección
1. Abre Postman
2. Click en **"Collections"** en la barra lateral
3. Click en **"+"** para crear nueva colección
4. Nombre: `ChurnInsight API`

#### 🧪 Test 1: Health Check (GET)
1. Click en tu colección → **"Add Request"**
2. Configurar:
   - **Nombre**: `Health Check`
   - **Método**: `GET`
   - **URL**: `http://localhost:8080/api/v1/health`
3. Click en **"Send"**
4. ✅ Deberías ver:
   ```json
   {
     "success": true,
     "message": "✅ ChurnInsight API está funcionando correctamente",
     "timestamp": "2025-12-20T..."
   }
   ```

#### 🎯 Test 2: Predicción Simple (POST)
1. **"Add Request"** → Nombre: `Predict - Cliente de Alto Riesgo`
2. Configurar:
   - **Método**: `POST`
   - **URL**: `http://localhost:8080/api/v1/predict`
   - **Headers**: 
     - Key: `Content-Type`
     - Value: `application/json`
   - **Body** → Seleccionar **"raw"** y **"JSON"**:
   ```json
   {
     "customerID": "TEST-001",
     "gender": "Female",
     "seniorCitizen": 0,
     "partner": "Yes",
     "dependents": "No",
     "tenure": 3,
     "phoneService": "Yes",
     "multipleLines": "No",
     "internetService": "Fiber optic",
     "onlineSecurity": "No",
     "onlineBackup": "No",
     "deviceProtection": "No",
     "techSupport": "No",
     "streamingTV": "Yes",
     "streamingMovies": "Yes",
     "contract": "Month-to-month",
     "paperlessBilling": "Yes",
     "paymentMethod": "Electronic check",
     "monthlyCharges": 89.50,
     "totalCharges": 268.50
   }
   ```
3. Click **"Send"**
4. ✅ Respuesta esperada:
   ```json
   {
     "success": true,
     "customerID": "TEST-001",
     "prediction": "Va a cancelar",
     "probability": 0.85,
     "riskLevel": "Alto",
     "topFactors": [
       "Tipo de contrato: Month-to-month",
       "Tenure: 3 meses",
       "Cargo mensual: $89.5"
     ],
     "confidence": 0.85,
     "highRisk": true,
     "probabilityPercentage": "85.0%"
   }
   ```

#### 💾 Guardar la Colección
1. Click derecho en la colección → **"Export"**
2. Seleccionar **"Collection v2.1"**
3. Guardar como: `ChurnInsight_Postman_Collection.json`

#### 📁 Colección para el Proyecto
Puedes guardar esto en tu repo:
```bash
mkdir -p /workspaces/JulietaChurnsight-bckend/postman
# Exporta la colección allí
```

---

## 2. 💤 Insomnia

### Instalación:
```bash
# Ubuntu/Debian
sudo snap install insomnia

# O descarga desde: https://insomnia.rest/download
```

### Paso a Paso:

#### 📝 Crear un Workspace
1. Abre Insomnia
2. Click en **"+"** → **"Request Collection"**
3. Nombre: `ChurnInsight API`

#### 🧪 Test 1: Health Check
1. Click en **"New HTTP Request"**
2. Nombre: `Health Check`
3. Configurar:
   - **Método**: `GET`
   - **URL**: `http://localhost:8080/api/v1/health`
4. Click en **"Send"**

#### 🎯 Test 2: Predicción
1. **"New HTTP Request"**
2. Nombre: `Predict - Alto Riesgo`
3. Configurar:
   - **Método**: `POST`
   - **URL**: `http://localhost:8080/api/v1/predict`
   - En la pestaña **"Body"** → Seleccionar **"JSON"**
   - Pegar el mismo JSON de arriba
4. Click en **"Send"**

#### 💡 Ventajas de Insomnia:
- ✅ Interfaz más limpia y moderna
- ✅ Resaltado de sintaxis mejor
- ✅ Soporte para GraphQL nativo
- ✅ Permite templates con variables

#### 📊 Visualización
Insomnia muestra:
- Timeline de la petición
- Tamaño de la respuesta
- Tiempo de respuesta
- Headers automáticamente

---

## 3. ⚡ Thunder Client (Extensión VSCode)

### Instalación:
```bash
# Desde VSCode:
1. Ctrl + Shift + X (Abrir extensiones)
2. Buscar "Thunder Client"
3. Click en "Install"
```

O usa el comando:
```bash
code --install-extension rangav.vscode-thunder-client
```

### Uso:

#### 🎯 Crear Request
1. Click en el ícono de rayo (⚡) en la barra lateral
2. **"New Request"**
3. Configurar:
   - **Método**: `GET`
   - **URL**: `http://localhost:8080/api/v1/health`
4. Click **"Send"**

#### 📁 Organizar con Colecciones
1. Click en **"Collections"** tab
2. **"New Collection"** → `ChurnInsight`
3. Click derecho → **"New Request"**
4. Configurar request POST similar a Postman

#### 💾 Guardar en el Proyecto
Thunder Client guarda automáticamente en:
```
.vscode/thunder-client/
├── thunder-collection_ChurnInsight.json
└── thunder-environment_local.json
```

#### 🌍 Variables de Entorno
1. Tab **"Env"** → **"New Environment"**
2. Nombre: `Local`
3. Configurar:
   ```json
   {
     "baseUrl": "http://localhost:8080",
     "apiVersion": "v1"
   }
   ```
4. Usar en requests: `{{baseUrl}}/api/{{apiVersion}}/predict`

---

## 4. 📡 REST Client (Extensión VSCode)

### Instalación:
```bash
code --install-extension humao.rest-client
```

### Uso:

#### 📝 Crear archivo .http
Crea: `/workspaces/JulietaChurnsight-bckend/api-tests.http`

```http
### 1. Health Check
GET http://localhost:8080/api/v1/health
Content-Type: application/json

###

### 2. Predicción - Cliente Alto Riesgo
POST http://localhost:8080/api/v1/predict
Content-Type: application/json

{
  "customerID": "TEST-001",
  "gender": "Female",
  "seniorCitizen": 0,
  "partner": "Yes",
  "dependents": "No",
  "tenure": 3,
  "phoneService": "Yes",
  "multipleLines": "No",
  "internetService": "Fiber optic",
  "onlineSecurity": "No",
  "onlineBackup": "No",
  "deviceProtection": "No",
  "techSupport": "No",
  "streamingTV": "Yes",
  "streamingMovies": "Yes",
  "contract": "Month-to-month",
  "paperlessBilling": "Yes",
  "paymentMethod": "Electronic check",
  "monthlyCharges": 89.50,
  "totalCharges": 268.50
}

###

### 3. Predicción - Cliente Bajo Riesgo
POST http://localhost:8080/api/v1/predict
Content-Type: application/json

{
  "customerID": "TEST-002",
  "gender": "Male",
  "seniorCitizen": 0,
  "partner": "Yes",
  "dependents": "Yes",
  "tenure": 60,
  "phoneService": "Yes",
  "multipleLines": "Yes",
  "internetService": "Fiber optic",
  "onlineSecurity": "Yes",
  "onlineBackup": "Yes",
  "deviceProtection": "Yes",
  "techSupport": "Yes",
  "streamingTV": "Yes",
  "streamingMovies": "Yes",
  "contract": "Two year",
  "paperlessBilling": "No",
  "paymentMethod": "Credit card (automatic)",
  "monthlyCharges": 95.00,
  "totalCharges": 5700.00
}

###

### 4. Con Variables
@baseUrl = http://localhost:8080
@apiVersion = v1

GET {{baseUrl}}/api/{{apiVersion}}/health

###
```

#### ▶️ Ejecutar:
1. Abrir archivo `.http`
2. Click en **"Send Request"** sobre cada petición
3. O usar atajo: `Ctrl + Alt + R`

#### 💡 Ventajas:
- ✅ Todo como código
- ✅ Se guarda en Git
- ✅ Sintaxis simple
- ✅ Separador `###` entre requests

---

## 5. 🖥️ Curl desde Terminal

### Ejemplos Listos:

#### Health Check:
```bash
curl -X GET http://localhost:8080/api/v1/health | jq
```

#### Predicción con formato bonito:
```bash
curl -X POST http://localhost:8080/api/v1/predict \
  -H "Content-Type: application/json" \
  -d '{
    "customerID": "TEST-001",
    "gender": "Female",
    "seniorCitizen": 0,
    "partner": "Yes",
    "dependents": "No",
    "tenure": 3,
    "phoneService": "Yes",
    "multipleLines": "No",
    "internetService": "Fiber optic",
    "onlineSecurity": "No",
    "onlineBackup": "No",
    "deviceProtection": "No",
    "techSupport": "No",
    "streamingTV": "Yes",
    "streamingMovies": "Yes",
    "contract": "Month-to-month",
    "paperlessBilling": "Yes",
    "paymentMethod": "Electronic check",
    "monthlyCharges": 89.50,
    "totalCharges": 268.50
  }' | jq
```

#### Guardar respuesta en archivo:
```bash
curl -X POST http://localhost:8080/api/v1/predict \
  -H "Content-Type: application/json" \
  -d @test-data.json \
  -o response.json
```

#### Ver headers de respuesta:
```bash
curl -i -X GET http://localhost:8080/api/v1/health
```

---

## 6. 🧪 Casos de Prueba Recomendados

### Caso 1: Cliente de ALTO Riesgo 🔴
**Características**:
- Nuevo cliente (tenure bajo: 1-6 meses)
- Contrato mes a mes
- Cargo mensual alto (>$80)
- Sin servicios adicionales

**Request**:
```json
{
  "customerID": "HIGH-RISK-001",
  "gender": "Male",
  "seniorCitizen": 0,
  "partner": "No",
  "dependents": "No",
  "tenure": 2,
  "phoneService": "Yes",
  "multipleLines": "No",
  "internetService": "Fiber optic",
  "onlineSecurity": "No",
  "onlineBackup": "No",
  "deviceProtection": "No",
  "techSupport": "No",
  "streamingTV": "No",
  "streamingMovies": "No",
  "contract": "Month-to-month",
  "paperlessBilling": "Yes",
  "paymentMethod": "Electronic check",
  "monthlyCharges": 95.00,
  "totalCharges": 190.00
}
```

**Resultado Esperado**:
- `probability` >= 0.70
- `riskLevel`: "Alto"
- `prediction`: "Va a cancelar"

---

### Caso 2: Cliente de BAJO Riesgo 🟢
**Características**:
- Cliente antiguo (tenure > 48 meses)
- Contrato de 2 años
- Con servicios adicionales
- Cargo razonable

**Request**:
```json
{
  "customerID": "LOW-RISK-001",
  "gender": "Female",
  "seniorCitizen": 1,
  "partner": "Yes",
  "dependents": "Yes",
  "tenure": 65,
  "phoneService": "Yes",
  "multipleLines": "Yes",
  "internetService": "DSL",
  "onlineSecurity": "Yes",
  "onlineBackup": "Yes",
  "deviceProtection": "Yes",
  "techSupport": "Yes",
  "streamingTV": "No",
  "streamingMovies": "No",
  "contract": "Two year",
  "paperlessBilling": "No",
  "paymentMethod": "Bank transfer (automatic)",
  "monthlyCharges": 55.00,
  "totalCharges": 3575.00
}
```

**Resultado Esperado**:
- `probability` <= 0.30
- `riskLevel`: "Bajo"
- `prediction`: "Va a continuar"

---

### Caso 3: Cliente de RIESGO MEDIO 🟡
**Características**:
- Tenure medio (12-24 meses)
- Contrato de 1 año
- Algunos servicios

**Request**:
```json
{
  "customerID": "MED-RISK-001",
  "gender": "Male",
  "seniorCitizen": 0,
  "partner": "Yes",
  "dependents": "No",
  "tenure": 18,
  "phoneService": "Yes",
  "multipleLines": "Yes",
  "internetService": "Fiber optic",
  "onlineSecurity": "Yes",
  "onlineBackup": "No",
  "deviceProtection": "No",
  "techSupport": "Yes",
  "streamingTV": "Yes",
  "streamingMovies": "Yes",
  "contract": "One year",
  "paperlessBilling": "Yes",
  "paymentMethod": "Credit card (automatic)",
  "monthlyCharges": 70.00,
  "totalCharges": 1260.00
}
```

**Resultado Esperado**:
- `probability`: 0.30 - 0.60
- `riskLevel`: "Medio"

---

### Caso 4: Datos Mínimos (Edge Case)
**Request**:
```json
{
  "customerID": "MIN-DATA-001",
  "gender": "Female",
  "seniorCitizen": 0,
  "partner": "No",
  "dependents": "No",
  "tenure": 1,
  "phoneService": "No",
  "multipleLines": "No phone service",
  "internetService": "No",
  "onlineSecurity": "No internet service",
  "onlineBackup": "No internet service",
  "deviceProtection": "No internet service",
  "techSupport": "No internet service",
  "streamingTV": "No internet service",
  "streamingMovies": "No internet service",
  "contract": "Month-to-month",
  "paperlessBilling": "Yes",
  "paymentMethod": "Mailed check",
  "monthlyCharges": 20.00,
  "totalCharges": 20.00
}
```

---

## 📊 Comparación de Herramientas

| Característica | Postman | Insomnia | Thunder Client | REST Client | Curl |
|---------------|---------|----------|----------------|-------------|------|
| **Instalación** | Desktop | Desktop | VSCode Ext. | VSCode Ext. | Built-in |
| **Interfaz** | Completa | Moderna | Simple | Código | Terminal |
| **Colecciones** | ✅ Sí | ✅ Sí | ✅ Sí | ⚠️ Manual | ❌ No |
| **Variables** | ✅ Sí | ✅ Sí | ✅ Sí | ✅ Sí | ⚠️ Shell vars |
| **Tests Automáticos** | ✅ Sí | ✅ Sí | ✅ Limitado | ❌ No | ⚠️ Scripts |
| **Exportar** | ✅ JSON | ✅ JSON | ✅ JSON | ⚠️ Archivo | ❌ No |
| **Git Friendly** | ⚠️ Medio | ⚠️ Medio | ✅ Sí | ✅ Sí | ✅ Sí |
| **Peso** | 🐘 Pesado | 🦖 Medio | 🐇 Ligero | 🐇 Ligero | 🐇 Ligero |

---

## 🎯 Recomendación para tu Proyecto

### Para Desarrollo Diario:
**Thunder Client** ⚡
- Ya estás en VSCode
- Rápido y ligero
- Se guarda en el repo

### Para Documentación del Proyecto:
**Archivo .http** 📡
- Versionable en Git
- Fácil de compartir
- Ejecutable desde VSCode

### Para Presentación/Demo:
**Postman Desktop** 🚀
- Interfaz profesional
- Fácil de mostrar
- Conocido por evaluadores

---

## 📁 Estructura Sugerida en tu Repo

```
JulietaChurnsight-bckend/
├── postman/
│   └── ChurnInsight_Collection.json
├── .vscode/
│   └── thunder-client/
│       └── thunder-collection_ChurnInsight.json
├── api-tests.http                      ⭐ RECOMENDADO
└── test-data/
    ├── high-risk-customer.json
    ├── low-risk-customer.json
    └── medium-risk-customer.json
```

---

## 🚀 Siguiente Paso

1. **Elige tu herramienta favorita** (recomiendo Thunder Client + archivo .http)
2. **Prueba los 4 casos de prueba** que te di arriba
3. **Documenta los resultados** 
4. **¡Listo para Semana 2!** (Validaciones)

---

## 💡 Tips Profesionales

1. **Naming Convention**:
   - `Predict - High Risk Customer`
   - `Predict - Low Risk Customer`
   - `Health Check`

2. **Organización**:
   - Carpeta para cada endpoint
   - Tests positivos y negativos separados

3. **Documentación**:
   - Agregar descripciones en cada request
   - Ejemplos de respuestas esperadas

4. **Variables**:
   - `{{baseUrl}}` para cambiar entre local/prod
   - `{{port}}` para diferentes puertos

---

¿Quieres que te ayude a configurar alguna de estas herramientas específicamente? 🎯
