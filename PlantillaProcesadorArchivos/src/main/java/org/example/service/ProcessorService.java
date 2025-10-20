package org.example.service;

import org.example.model.InputData;
import org.example.model.OutputData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * PLANTILLA - Servicio de PROCESAMIENTO (Transform).
 * Contiene la lógica de negocio para transformar los datos de entrada en salida.
 */
public class ProcessorService {

    /**
     * Procesa una lista de InputData y la transforma en una lista de OutputData.
     */
    public List<OutputData> processData(List<InputData> inputs) {
        // [!] EDITA ESTO: Esta es tu lógica de negocio principal.

        // Ejemplo: Agrupar por 'category' usando un HashMap
        // [cite: 1084-1087, 1104-1109]
        Map<String, OutputData> analysisMap = new HashMap<>();

        // Itera sobre cada dato de entrada
        for (InputData input : inputs) {
            String category = input.getCategory();

            // Busca la categoría. Si no existe, la crea y la guarda en el mapa.
            OutputData stats = analysisMap.computeIfAbsent(
                    category,
                    k -> new OutputData(k, 0, 0.0) // k es la 'category'
            );

            // Actualiza los contadores para esa categoría
            stats.setTotalItems(stats.getTotalItems() + 1);
            stats.setTotalValue(stats.getTotalValue() + input.getValue());
        }

        // Al final, convierte los valores del mapa (OutputData) en una Lista
        return analysisMap.values().stream().collect(Collectors.toList());
    }
}