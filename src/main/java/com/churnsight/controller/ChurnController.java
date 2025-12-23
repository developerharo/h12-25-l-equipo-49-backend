package com.churnsight.controller;

import com.churnsight.dto.ChurnPredictionRequest;
import com.churnsight.dto.ChurnPredictionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * Controller REST para manejar las predicciones de churn.
 * 
 * Este controlador es el punto de entrada de la API y maneja todas las peticiones
 * relacionadas con la predicción de deserción de clientes.
 * 
 * Endpoints disponibles:
 * - POST /api/v1/predict - Realiza una predicción de churn
 * - GET /api/v1/health - Verifica el estado del servicio
 * 
 * @author H12-25-L-Equipo-49
 * @version 1.0
 */
@RestController
@CrossOrigin(origins = "*")  // Permite peticiones desde cualquier origen (CORS)
@RequestMapping("/api/v1")
public class ChurnController {

    /**
     * Endpoint principal para predecir churn de un cliente.
     * 
     * Este endpoint recibe los datos de un cliente y devuelve una predicción
     * sobre si el cliente va a cancelar el servicio o no.
     * 
     * SEMANA 1: Por ahora devuelve una predicción SIMULADA (mock)
     * SEMANA 2-3: Se implementará el algoritmo real de predicción
     * 
     * @param request DTO con todos los datos del cliente
     * @return ResponseEntity con la predicción y probabilidad
     * 
     * Ejemplo de request JSON:
     * {
     *   "customerID": "7590-VHVEG",
     *   "gender": "Female",
     *   "seniorCitizen": 0,
     *   "tenure": 1,
     *   "monthlyCharges": 29.85,
     *   "contract": "Month-to-month",
     *   ...
     * }
     * 
     * Ejemplo de response JSON:
     * {
     *   "success": true,
     *   "customerID": "7590-VHVEG",
     *   "prediction": "Va a cancelar",
     *   "probability": 0.76,
     *   "riskLevel": "Alto",
     *   "message": "Cliente con 76% de probabilidad de cancelar...",
     *   "timestamp": "2025-12-20T10:30:45"
     * }
     */
    @PostMapping(
            value = "/predict",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<ChurnPredictionResponse> predict(
            @RequestBody ChurnPredictionRequest request) {
        
        // Log para desarrollo (ver datos recibidos en consola)
        System.out.println("=== PREDICCIÓN SOLICITADA ===");
        System.out.println("Cliente ID: " + request.getCustomerID());
        System.out.println("Tenure: " + request.getTenure() + " meses");
        System.out.println("Cargo Mensual: $" + request.getMonthlyCharges());
        System.out.println("Tipo de Contrato: " + request.getContract());
        
        // ===================================================================
        // LÓGICA DE PREDICCIÓN SIMULADA (MOCK) - SEMANA 1
        // ===================================================================
        // En la Semana 2-3 esto se reemplazará por un servicio real
        
        // Calcular una probabilidad simple basada en algunos factores
        double probability = calculateMockProbability(request);
        
        // Determinar la predicción basada en la probabilidad
        String prediction = probability >= 0.5 ? "Va a cancelar" : "Va a continuar";
        
        // Construir la respuesta usando el patrón Builder
        ChurnPredictionResponse response = ChurnPredictionResponse.builder()
                .success(true)
                .customerID(request.getCustomerID())
                .prediction(prediction)
                .probability(probability)
                .timestamp(LocalDateTime.now())
                .confidence(0.85) // Confianza simulada del modelo
                .topFactors(new String[]{
                    "Tipo de contrato: " + request.getContract(),
                    "Tenure: " + request.getTenure() + " meses",
                    "Cargo mensual: $" + request.getMonthlyCharges()
                })
                .build();
        
        // Calcular el nivel de riesgo automáticamente
        response.calculateRiskLevel();
        
        // Generar mensaje descriptivo
        response.generateMessage();
        
        // Log de respuesta
        System.out.println("Predicción: " + prediction);
        System.out.println("Probabilidad: " + response.getProbabilityPercentage());
        System.out.println("Nivel de Riesgo: " + response.getRiskLevel());
        System.out.println("=============================\n");
        
        // Retornar respuesta con código HTTP 200 (OK)
        return ResponseEntity.ok(response);
    }
    
    /**
     * Calcula una probabilidad SIMULADA de churn basada en reglas simples.
     * 
     * IMPORTANTE: Esta es una versión MOCK para la Semana 1.
     * En las próximas semanas se implementará un algoritmo más sofisticado.
     * 
     * Factores considerados:
     * - Tenure (antigüedad): Clientes nuevos tienen más probabilidad de irse
     * - Tipo de contrato: Month-to-month tiene más riesgo
     * - Cargo mensual: Cargos altos pueden indicar insatisfacción
     * 
     * @param request Datos del cliente
     * @return Probabilidad entre 0.0 y 1.0
     */
    private double calculateMockProbability(ChurnPredictionRequest request) {
        double probability = 0.3; // Probabilidad base
        
        // Factor 1: Tenure (antigüedad del cliente)
        // Clientes nuevos (< 12 meses) tienen mayor riesgo
        if (request.getTenure() != null) {
            if (request.getTenure() < 6) {
                probability += 0.25;
            } else if (request.getTenure() < 12) {
                probability += 0.15;
            } else if (request.getTenure() > 48) {
                probability -= 0.15; // Clientes antiguos son más leales
            }
        }
        
        // Factor 2: Tipo de contrato
        // Contratos mes a mes tienen mayor riesgo de cancelación
        if ("Month-to-month".equals(request.getContract())) {
            probability += 0.20;
        } else if ("Two year".equals(request.getContract())) {
            probability -= 0.15;
        }
        
        // Factor 3: Cargo mensual alto puede indicar insatisfacción
        if (request.getMonthlyCharges() != null && request.getMonthlyCharges() > 80) {
            probability += 0.10;
        }
        
        // Factor 4: Servicios adicionales (clientes con más servicios son más leales)
        if (request.hasAdditionalServices()) {
            probability -= 0.10;
        }
        
        // Asegurar que la probabilidad esté entre 0 y 1
        probability = Math.max(0.0, Math.min(1.0, probability));
        
        // Redondear a 2 decimales
        return Math.round(probability * 100.0) / 100.0;
    }

    /**
     * Endpoint de salud (health check) para verificar que el servicio está funcionando.
     * 
     * Este endpoint es útil para:
     * - Monitoreo de infraestructura
     * - Verificar que la API está activa antes de hacer requests
     * - Pruebas de conexión básicas
     * 
     * @return ResponseEntity con el estado del servicio
     * 
     * Ejemplo de response:
     * {
     *   "success": true,
     *   "message": "ChurnInsight API está funcionando correctamente",
     *   "timestamp": "2025-12-20T10:30:45",
     *   "version": "1.0"
     * }
     */
    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ChurnPredictionResponse> health() {
        // Crear una respuesta simple de salud
        ChurnPredictionResponse healthResponse = ChurnPredictionResponse.builder()
                .success(true)
                .message("✅ ChurnInsight API está funcionando correctamente")
                .timestamp(LocalDateTime.now())
                .build();
        
        return ResponseEntity.ok(healthResponse);
    }
}
