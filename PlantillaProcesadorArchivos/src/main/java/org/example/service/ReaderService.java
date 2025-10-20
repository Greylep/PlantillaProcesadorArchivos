package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.example.model.InputData; // [!] CAMBIA ESTO a tu POJO de entrada

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * PLANTILLA - Servicio de LECTURA (Extract).
 * Contiene todos los métodos para leer datos de diferentes archivos.
 */
public class ReaderService {
    // Usamos un Logger para registrar mensajes (mejor que System.out.println)
    // [cite: 1121-1129]
    private static final Logger LOGGER = Logger.getLogger(ReaderService.class.getName());

    /**
     * Lee un archivo CSV y lo mapea a una lista de POJOs.
     * [cite: 350-355]
     */
    public List<InputData> readCsv(String filePath) {
        // [!] EDITA ESTO: Configura el formato de tu CSV
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(';')          // Define tu separador (ej. ';' o ',')
                .setHeader()                // Asume que la fila 1 es encabezado
                .setSkipHeaderRecord(true)  // Salta la fila 1 al leer datos
                .setQuote(null)             // Ignora las comillas (como en tu 'events.csv')
                //.setQuote('"')            // O, usa esto si tu CSV las usa (como en 'crashes.csv')
                .build();

        // Usamos try-with-resources para que 'reader' y 'parser' se cierren solos
        // [cite: 1116-1119]
        try (Reader reader = new FileReader(filePath);
             CSVParser parser = new CSVParser(reader, format)) {

            // Usamos Streams y Lambdas (moderno) para convertir el CSV
            return parser.stream()
                    .map(record -> {
                        // [!] EDITA ESTO: Mapea las columnas del CSV a tu POJO
                        InputData data = new InputData();
                        data.setId(record.get("id")); // "id" es el nombre del encabezado
                        data.setCategory(record.get("category"));
                        data.setValue(Double.parseDouble(record.get("value"))); // ¡Recuerda convertir tipos!
                        return data;
                    })
                    .collect(Collectors.toList()); // Recopila todo en una Lista

        } catch (IOException e) { // Atrapa errores si el archivo no existe
            LOGGER.log(Level.SEVERE, "Error al leer CSV: " + filePath, e);
            return new ArrayList<>(); // Devuelve lista vacía en error
        }
    }

    /**
     * Lee un archivo JSON y lo mapea a una lista de POJOs.
     * [cite: 453-456]
     */
    public List<InputData> readJson(String filePath) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            // Lee el archivo y usa TypeReference para decirle a Jackson
            // que es una "Lista de InputData"
            return objectMapper.readValue(
                    new FileReader(filePath),
                    new TypeReference<List<InputData>>() {} // [!] CAMBIA InputData
            );
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error al leer JSON: " + filePath, e);
            return new ArrayList<>();
        }
    }
}