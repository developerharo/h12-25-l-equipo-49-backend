# 📋 Plan de Trabajo ChurnInsight - 6 Semanas
## Hackathon Backend API REST con Spring Boot

---

## 🎯 Objetivo del Proyecto
Crear una API REST profesional que prediga si un cliente va a cancelar (churn) un servicio de telecomunicaciones, usando Spring Boot y siguiendo las mejores prácticas de desarrollo.

---

## 📊 Dataset Analizado
**Archivo**: `WA_Fn-UseC_-Telco-Customer-Churn.csv`
- **Registros**: 7,045 clientes
- **Campos**: 20 columnas
- **Target**: Churn (Yes/No)

### Campos del Dataset:
```
1. customerID          - ID único del cliente
2. gender             - Género (Male/Female)
3. SeniorCitizen      - Es adulto mayor (0/1)
4. Partner            - Tiene pareja (Yes/No)
5. Dependents         - Tiene dependientes (Yes/No)
6. tenure             - Meses como cliente (número)
7. PhoneService       - Servicio telefónico (Yes/No)
8. MultipleLines      - Líneas múltiples (Yes/No/No phone service)
9. InternetService    - Servicio internet (DSL/Fiber optic/No)
10. OnlineSecurity    - Seguridad online (Yes/No/No internet service)
11. OnlineBackup      - Backup online (Yes/No/No internet service)
12. DeviceProtection  - Protección de dispositivo (Yes/No/No internet service)
13. TechSupport       - Soporte técnico (Yes/No/No internet service)
14. StreamingTV       - TV streaming (Yes/No/No internet service)
15. StreamingMovies   - Películas streaming (Yes/No/No internet service)
16. Contract          - Tipo de contrato (Month-to-month/One year/Two year)
17. PaperlessBilling  - Factura sin papel (Yes/No)
18. PaymentMethod     - Método de pago
19. MonthlyCharges    - Cargo mensual (decimal)
20. TotalCharges      - Cargo total (decimal)
21. Churn             - ¿Se fue? (Yes/No) ⭐ OBJETIVO
```

---

## 🗓️ SEMANA 1: Fundamentos y Estructura Base

### Objetivos de Aprendizaje:
- ✅ Entender la arquitectura de capas (Controller → Service → Repository)
- ✅ Comprender qué es un DTO vs un Entity
- ✅ Aprender sobre REST y verbos HTTP

### Tareas:
1. **Día 1-2: Crear estructura de carpetas**
   ```
   src/main/java/com/churnsight/
   ├── dto/              → Objetos para recibir/enviar datos
   ├── model/            → Entidades de base de datos
   ├── service/          → Lógica de negocio
   ├── repository/       → Acceso a datos
   ├── controller/       → Endpoints REST
   └── exception/        → Manejo de errores
   ```

2. **Día 3-4: Crear DTOs básicos**
   - `ChurnPredictionRequest.java` - Lo que envía el cliente
   - `ChurnPredictionResponse.java` - Lo que devuelve la API
   - Con TODOS los campos del dataset
   - **Bien documentado con comentarios**

3. **Día 5: Crear Controller básico**
   - Endpoint POST `/api/v1/predict`
   - Solo recibe datos, aún no predice (retorna mock)
   
4. **Día 6-7: Primera prueba con Postman**
   - Instalar Postman
   - Crear primera colección
   - Hacer prueba del endpoint

**Entregable Semana 1**: 
- ✅ Estructura completa creada
- ✅ DTOs documentados
- ✅ Endpoint que recibe datos (sin predicción real aún)
- ✅ Prueba exitosa en Postman

---

## 🗓️ SEMANA 2: Validaciones y Service Layer

### Objetivos de Aprendizaje:
- ✅ Usar anotaciones de validación (@NotNull, @NotBlank, etc.)
- ✅ Implementar capa de servicio (separar lógica del controller)
- ✅ Manejo básico de excepciones

### Tareas:
1. **Día 1-2: Agregar validaciones a DTOs**
   ```java
   @NotNull(message = "El género es obligatorio")
   private String gender;
   
   @Min(value = 0, message = "Tenure no puede ser negativo")
   private Integer tenure;
   
   @DecimalMin(value = "0.0", message = "Cargo mensual debe ser positivo")
   private Double monthlyCharges;
   ```

2. **Día 3-4: Crear ChurnPredictionService**
   - Método `predictChurn()` con lógica simulada (mock)
   - Calcular probabilidad basada en reglas simples
   - Documentar cada regla con comentarios

3. **Día 5-6: Manejo de errores básico**
   - Clase `GlobalExceptionHandler`
   - Manejar errores de validación
   - Respuestas de error estructuradas

4. **Día 7: Testing con casos edge**
   - Probar con datos inválidos
   - Verificar mensajes de error
   - Documentar casos de prueba

**Entregable Semana 2**:
- ✅ Validaciones funcionando
- ✅ Servicio con lógica mock pero realista
- ✅ Manejo de errores implementado
- ✅ 5+ casos de prueba documentados

---

## 🗓️ SEMANA 3: Persistencia con Base de Datos H2

### Objetivos de Aprendizaje:
- ✅ Entender JPA y Entities
- ✅ Crear y usar Repositories
- ✅ Guardar predicciones en base de datos

### Tareas:
1. **Día 1-2: Configurar H2 Database**
   - Configurar `application.properties`
   - Habilitar consola H2
   - Crear tabla para predicciones

2. **Día 3-4: Crear Entidades**
   - `ChurnPrediction.java` (Entity)
   - Anotar con @Entity, @Id, etc.
   - Mapear todos los campos importantes

3. **Día 5-6: Crear Repository**
   - Interface `ChurnPredictionRepository`
   - Extender `JpaRepository`
   - Métodos de consulta personalizados

4. **Día 7: Integrar persistencia al servicio**
   - Guardar cada predicción en BD
   - Consultar historial
   - Probar con consola H2

**Entregable Semana 3**:
- ✅ Base de datos funcionando
- ✅ Predicciones guardadas correctamente
- ✅ Consultas funcionando
- ✅ Documentación de esquema de BD

---

## 🗓️ SEMANA 4: Endpoints Adicionales y Estadísticas

### Objetivos de Aprendizaje:
- ✅ Crear múltiples endpoints RESTful
- ✅ Consultas agregadas con JPA
- ✅ Paginación de resultados

### Tareas:
1. **Día 1-2: Endpoint GET /stats**
   ```json
   {
     "total_evaluados": 500,
     "tasa_churn": 0.23,
     "churn_predicho": 115,
     "no_churn_predicho": 385
   }
   ```

2. **Día 3-4: Endpoint GET /history**
   - Obtener últimas predicciones
   - Implementar paginación
   - Filtros por fecha

3. **Día 5-6: Endpoint GET /customer/{id}**
   - Buscar predicción por customerID
   - Manejo de "no encontrado"

4. **Día 7: Documentar todos los endpoints**
   - Crear tabla con todos los endpoints
   - Ejemplos de request/response
   - Códigos de respuesta HTTP

**Entregable Semana 4**:
- ✅ 4 endpoints funcionando:
  - POST /predict
  - GET /stats
  - GET /history
  - GET /customer/{id}
- ✅ Documentación completa de API
- ✅ Colección Postman actualizada

---

## 🗓️ SEMANA 5: Mejora del Algoritmo y Features Opcionales

### Objetivos de Aprendizaje:
- ✅ Mejorar lógica de predicción
- ✅ Agregar features avanzadas opcionales
- ✅ Optimización y refactoring

### Tareas:
1. **Día 1-3: Mejorar algoritmo de predicción**
   - Implementar scoring ponderado
   - Usar más campos del dataset
   - Ajustar pesos basado en análisis de datos

2. **Día 4-5: Feature Opcional - Batch Prediction**
   - Endpoint POST /predict/batch
   - Recibir lista de clientes
   - Procesar y devolver lista de predicciones

3. **Día 6: Feature Opcional - Top Risk Customers**
   - Endpoint GET /customers/high-risk
   - Ordenar por probabilidad de churn
   - Retornar top 10

4. **Día 7: Refactoring y Clean Code**
   - Revisar código duplicado
   - Mejorar nombres de variables
   - Agregar más comentarios explicativos

**Entregable Semana 5**:
- ✅ Algoritmo mejorado con mayor precisión
- ✅ Al menos 1 feature opcional implementada
- ✅ Código limpio y bien documentado

---

## 🗓️ SEMANA 6: Testing, Documentación y Presentación

### Objetivos de Aprendizaje:
- ✅ Testing básico con JUnit
- ✅ Documentación profesional
- ✅ Preparar demo/presentación

### Tareas:
1. **Día 1-2: Tests Unitarios**
   - Test de ChurnPredictionService
   - Test de validaciones
   - Test de cálculos

2. **Día 3: Tests de Integración**
   - Test de endpoints completos
   - Test de persistencia

3. **Día 4-5: Documentación Final**
   - README.md profesional
   - Guía de instalación
   - Guía de uso con ejemplos
   - Arquitectura del proyecto

4. **Día 6: Preparar Presentación**
   - Demo en vivo
   - Slides explicativas (opcional)
   - Casos de uso reales

5. **Día 7: Últimos ajustes**
   - Revisar TODO el código
   - Verificar todos los endpoints
   - Pulir documentación

**Entregable Semana 6**:
- ✅ Tests pasando exitosamente
- ✅ README completo y profesional
- ✅ Demo funcional lista
- ✅ Proyecto 100% listo para presentar

---

## 📚 Recursos de Aprendizaje Recomendados

### Durante el desarrollo:
1. **Spring Boot Docs**: https://docs.spring.io/spring-boot/docs/current/reference/html/
2. **Baeldung Spring Tutorials**: https://www.baeldung.com/spring-tutorial
3. **REST API Best Practices**: https://restfulapi.net/

### Para consultar:
- Anotaciones de validación: `@Valid`, `@NotNull`, `@Min`, `@Max`, etc.
- HTTP Status Codes: 200 (OK), 201 (Created), 400 (Bad Request), 404 (Not Found), 500 (Server Error)
- JSON: Formato de intercambio de datos

---

## 🎯 Criterios de Éxito del Proyecto

### Obligatorios (MVP):
- [x] API REST funcional con al menos POST /predict
- [x] Validación de datos de entrada
- [x] Respuesta con predicción y probabilidad
- [x] Documentación básica (README)
- [x] 3 ejemplos de prueba

### Opcionales (Para destacar):
- [ ] Endpoint /stats con estadísticas
- [ ] Persistencia en base de datos
- [ ] Tests automatizados
- [ ] Batch prediction
- [ ] Explicabilidad (top 3 factores)
- [ ] Contenerización con Docker

---

## 💡 Consejos para el Éxito

1. **No te apures**: Mejor hacer poco pero bien hecho que mucho a medias
2. **Comenta tu código**: Explica el "por qué", no solo el "qué"
3. **Prueba constantemente**: Después de cada cambio, prueba con Postman
4. **Guarda tu progreso**: Commits frecuentes en Git
5. **Pide ayuda**: Si algo no funciona, pregunta
6. **Documenta todo**: Tu yo del futuro te lo agradecerá

---

## 📞 Siguiente Paso

**Empezamos con Semana 1, Día 1**: Crear la estructura de carpetas completa.

¿Listo para comenzar? 🚀
