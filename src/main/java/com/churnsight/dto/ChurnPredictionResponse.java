package com.churnsight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO (Data Transfer Object) para devolver la respuesta de predicción al cliente.
 * 
 * Este objeto contiene el resultado de la predicción de churn, incluyendo:
 * - La predicción (si va a cancelar o no)
 * - La probabilidad asociada
 * - Información adicional útil
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Data // Lombok: Genera getters, setters, toString, equals, hashCode
@NoArgsConstructor // Constructor sin parámetros
@AllArgsConstructor // Constructor con todos los parámetros
@Builder // Patrón Builder para crear objetos de forma más legible
public class ChurnPredictionResponse {
    
    // ============================================================
    // RESULTADO DE LA PREDICCIÓN
    // ============================================================
    
    /**
     * Indica si la operación fue exitosa
     * true = La predicción se realizó correctamente
     * false = Hubo algún error
     */
    private Boolean success;
    
    /**
     * ID del cliente que fue evaluado
     * Útil para rastrear la predicción
     */
    private String customerID;
    
    /**
     * Predicción de churn (deserción del cliente)
     * Valores posibles:
     * - "Va a cancelar" / "Will Churn" = Cliente propenso a irse
     * - "Va a continuar" / "Will Stay" = Cliente se mantendrá
     */
    private String prediction;
    
    /**
     * Probabilidad de que el cliente cancele el servicio
     * Rango: 0.0 a 1.0 (0% a 100%)
     * 
     * Ejemplos:
     * - 0.85 = 85% de probabilidad de churn (ALTO RIESGO)
     * - 0.45 = 45% de probabilidad de churn (MEDIO RIESGO)
     * - 0.15 = 15% de probabilidad de churn (BAJO RIESGO)
     */
    private Double probability;
    
    /**
     * Categoría de riesgo basada en la probabilidad
     * Valores posibles:
     * - "Alto" (probability >= 0.7)
     * - "Medio" (0.4 <= probability < 0.7)
     * - "Bajo" (probability < 0.4)
     */
    private String riskLevel;
    
    // ============================================================
    // INFORMACIÓN ADICIONAL
    // ============================================================
    
    /**
     * Mensaje adicional con información sobre la predicción
     * Puede incluir recomendaciones o explicaciones
     */
    private String message;
    
    /**
     * Timestamp (marca de tiempo) de cuándo se realizó la predicción
     * Formato: "2025-12-20T10:30:45"
     */
    private LocalDateTime timestamp;
    
    /**
     * Factores principales que influyen en la predicción (OPCIONAL)
     * Los 3 factores más relevantes que contribuyen al resultado
     * 
     * Ejemplo: ["Contrato mes a mes", "Tenure bajo", "Método de pago: cheque electrónico"]
     */
    private String[] topFactors;
    
    /**
     * Confianza del modelo en la predicción (OPCIONAL)
     * Rango: 0.0 a 1.0
     * Indica qué tan "seguro" está el modelo de su predicción
     */
    private Double confidence;
    
    // ============================================================
    // MÉTODOS DE UTILIDAD
    // ============================================================
    
    /**
     * Calcula y establece el nivel de riesgo basado en la probabilidad
     * Este método se debe llamar después de calcular la probabilidad
     */
    public void calculateRiskLevel() {
        if (probability == null) {
            this.riskLevel = "Desconocido";
            return;
        }
        
        if (probability >= 0.7) {
            this.riskLevel = "Alto";
        } else if (probability >= 0.4) {
            this.riskLevel = "Medio";
        } else {
            this.riskLevel = "Bajo";
        }
    }
    
    /**
     * Genera un mensaje descriptivo basado en la predicción
     * Este método se puede llamar para crear un mensaje personalizado
     */
    public void generateMessage() {
        if (prediction == null || probability == null) {
            this.message = "No se pudo generar la predicción";
            return;
        }
        
        if (prediction.contains("cancelar") || prediction.contains("Churn")) {
            this.message = String.format(
                "⚠️ Cliente con %.0f%% de probabilidad de cancelar. " +
                "Nivel de riesgo: %s. Se recomienda tomar acción preventiva.",
                probability * 100,
                riskLevel
            );
        } else {
            this.message = String.format(
                "✅ Cliente con solo %.0f%% de probabilidad de cancelar. " +
                "Nivel de riesgo: %s. Cliente estable.",
                probability * 100,
                riskLevel
            );
        }
    }
    
    /**
     * Verifica si el cliente es de alto riesgo
     * @return true si la probabilidad de churn es >= 70%
     */
    public boolean isHighRisk() {
        return probability != null && probability >= 0.7;
    }
    
    /**
     * Obtiene el porcentaje de probabilidad formateado
     * @return String con el porcentaje (ej: "76.5%")
     */
    public String getProbabilityPercentage() {
        if (probability == null) {
            return "N/A";
        }
        return String.format("%.1f%%", probability * 100);
    }
}
