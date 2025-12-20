package com.churnsight.controller;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")  // Permite cualquier origen
@RequestMapping("/api/v1")
public class ChurnController {

    /**
     * Endpoint POST que recibe JSON y devuelve JSON
     */
    @PostMapping(
            value = "/predict",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String, Object>> predict(@RequestBody Map<String, Object> payload) {
        
        // Imprimir los datos recibidos en consola
        System.out.println("Datos recibidos: " + payload);
        
        // Crear respuesta JSON
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("success", true);
        respuesta.put("message", "Conexión Exitosa: El servidor recibió los datos del cliente");
        respuesta.put("timestamp", OffsetDateTime.now().toString());
        respuesta.put("datosRecibidos", payload);
        
        return ResponseEntity.ok(respuesta);
    }

    /**
     * Endpoint GET simple para verificar que el servidor está activo
     */
    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "message", "El servidor está funcionando"
        ));
    }
}
