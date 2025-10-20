package org.example.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * PLANTILLA - POJO (Molde) para los datos de SALIDA.
 * Representa la estructura de tu reporte final (el JSON o XML).
 *
 * [!] EDITA ESTO:
 * - Cambia el nombre de la clase (ej. "AppAnalysis")
 * - Añade los campos que tendrá tu reporte.
 *
 * @NoArgsConstructor: Crea un constructor vacío ( new OutputData() ).
 * Es útil para algunas librerías.
 * @AllArgsConstructor: Crea un constructor con todos los campos.
 * Es útil para crear objetos rápidamente (ej. en el servicio).
 * [cite: 1076]
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OutputData {
    // [!] EDITA ESTOS CAMPOS
    private String categoryName;
    private long totalItems;
    private double totalValue;
    // ...
}