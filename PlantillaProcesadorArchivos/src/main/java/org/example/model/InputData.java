package org.example.model;

import lombok.Data;

/**
 * PLANTILLA - POJO (Molde) para los datos de ENTRADA.
 * Representa una fila de tu CSV o una entrada de tu JSON/XML.
 *
 * [!] EDITA ESTO:
 * - Cambia el nombre de la clase (ej. "CrashReport")
 * - Añade los campos (variables) que coincidan con tus datos de entrada.
 *
 * La anotación @Data de Lombok crea automáticamente:
 * - Getters (ej. getId(), getCategory())
 * - Setters (ej. setId(...), setCategory(...))
 * - Un método toString() (para imprimir el objeto)
 * - Métodos equals() y hashCode()
 * [cite: 1077-1078]
 */
@Data
public class InputData {
    // [!] EDITA ESTOS CAMPOS
    private String id;
    private String category;
    private double value;
    // ...
}