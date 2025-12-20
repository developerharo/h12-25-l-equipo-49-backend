package com.churnsight.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO (Data Transfer Object) para recibir datos del cliente en la petición de predicción.
 * 
 * Este objeto representa todos los datos necesarios para predecir si un cliente
 * va a cancelar (churn) el servicio de telecomunicaciones.
 * 
 * Basado en el dataset: WA_Fn-UseC_-Telco-Customer-Churn.csv
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Data // Lombok: Genera getters, setters, toString, equals, hashCode automáticamente
@NoArgsConstructor // Lombok: Genera constructor sin parámetros
@AllArgsConstructor // Lombok: Genera constructor con todos los parámetros
public class ChurnPredictionRequest {
    
    // ============================================================
    // INFORMACIÓN DEMOGRÁFICA DEL CLIENTE
    // ============================================================
    
    /**
     * ID único del cliente
     * Ejemplo: "7590-VHVEG"
     */
    private String customerID;
    
    /**
     * Género del cliente
     * Valores posibles: "Male", "Female"
     */
    private String gender;
    
    /**
     * Indica si el cliente es adulto mayor (65+ años)
     * Valores: 0 = No, 1 = Sí
     */
    private Integer seniorCitizen;
    
    /**
     * Indica si el cliente tiene pareja
     * Valores posibles: "Yes", "No"
     */
    private String partner;
    
    /**
     * Indica si el cliente tiene dependientes (hijos, familiares, etc.)
     * Valores posibles: "Yes", "No"
     */
    private String dependents;
    
    // ============================================================
    // INFORMACIÓN DE SERVICIO Y CUENTA
    // ============================================================
    
    /**
     * Número de meses que el cliente ha estado con la compañía
     * Rango: 0 - 72 meses
     * Mayor tenure = cliente más leal
     */
    private Integer tenure;
    
    /**
     * Indica si el cliente tiene servicio telefónico
     * Valores posibles: "Yes", "No"
     */
    private String phoneService;
    
    /**
     * Indica si el cliente tiene múltiples líneas telefónicas
     * Valores posibles: "Yes", "No", "No phone service"
     */
    private String multipleLines;
    
    /**
     * Tipo de servicio de Internet que tiene el cliente
     * Valores posibles: "DSL", "Fiber optic", "No"
     */
    private String internetService;
    
    /**
     * Indica si el cliente tiene servicio de seguridad online
     * Valores posibles: "Yes", "No", "No internet service"
     */
    private String onlineSecurity;
    
    /**
     * Indica si el cliente tiene servicio de backup online
     * Valores posibles: "Yes", "No", "No internet service"
     */
    private String onlineBackup;
    
    /**
     * Indica si el cliente tiene protección de dispositivos
     * Valores posibles: "Yes", "No", "No internet service"
     */
    private String deviceProtection;
    
    /**
     * Indica si el cliente tiene soporte técnico
     * Valores posibles: "Yes", "No", "No internet service"
     */
    private String techSupport;
    
    /**
     * Indica si el cliente tiene servicio de streaming de TV
     * Valores posibles: "Yes", "No", "No internet service"
     */
    private String streamingTV;
    
    /**
     * Indica si el cliente tiene servicio de streaming de películas
     * Valores posibles: "Yes", "No", "No internet service"
     */
    private String streamingMovies;
    
    // ============================================================
    // INFORMACIÓN DE FACTURACIÓN Y PAGO
    // ============================================================
    
    /**
     * Tipo de contrato del cliente
     * Valores posibles: "Month-to-month", "One year", "Two year"
     * Los contratos más largos tienen menor probabilidad de churn
     */
    private String contract;
    
    /**
     * Indica si el cliente usa facturación sin papel (electrónica)
     * Valores posibles: "Yes", "No"
     */
    private String paperlessBilling;
    
    /**
     * Método de pago del cliente
     * Valores posibles: 
     * - "Electronic check"
     * - "Mailed check"
     * - "Bank transfer (automatic)"
     * - "Credit card (automatic)"
     */
    private String paymentMethod;
    
    /**
     * Cargo mensual en dólares que el cliente paga
     * Rango típico: $18.25 - $118.75
     */
    private Double monthlyCharges;
    
    /**
     * Total de cargos acumulados que el cliente ha pagado
     * Se calcula como: monthlyCharges * tenure (aproximadamente)
     */
    private Double totalCharges;
    
    // ============================================================
    // MÉTODOS ADICIONALES
    // ============================================================
    
    /**
     * Valida si los datos básicos del request están presentes
     * @return true si los campos obligatorios no son nulos
     */
    public boolean hasBasicData() {
        return customerID != null && 
               gender != null && 
               tenure != null && 
               monthlyCharges != null;
    }
    
    /**
     * Verifica si el cliente tiene servicios adicionales (más allá de básicos)
     * @return true si tiene al menos un servicio adicional
     */
    public boolean hasAdditionalServices() {
        return "Yes".equals(onlineSecurity) ||
               "Yes".equals(onlineBackup) ||
               "Yes".equals(deviceProtection) ||
               "Yes".equals(techSupport);
    }
    
    /**
     * Verifica si el cliente tiene servicios de streaming
     * @return true si tiene TV o Movies streaming
     */
    public boolean hasStreamingServices() {
        return "Yes".equals(streamingTV) || "Yes".equals(streamingMovies);
    }
}
