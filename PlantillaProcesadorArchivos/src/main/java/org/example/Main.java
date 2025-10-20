package org.example;

import org.example.model.InputData;
import org.example.model.OutputData;
import org.example.service.ProcessorService;
import org.example.service.ReaderService;
import org.example.service.WriterService;
import java.util.List;

/**
 * PLANTILLA - Clase principal que orquesta el proceso ETL (Extract, Transform, Load).
 * Esta es la arquitectura de tu ProcesadorLogs.
 * [cite: 1203-1208]
 */
public class Main {

    /**
     * Punto de entrada de la aplicación.
     */
    public static void main(String[] args) {

        // --- 0. Configuración ---
        // [!] EDITA ESTO: Define tus archivos de entrada y salida
        final String INPUT_FILE_PATH = "input.csv"; // O "input.json"
        final String OUTPUT_JSON_PATH = "report.json";
        final String OUTPUT_XML_PATH = "report.xml";

        // --- 1. Instanciar Servicios ---
        // Creamos un objeto para cada uno de nuestros servicios
        ReaderService readerService = new ReaderService();
        ProcessorService processorService = new ProcessorService();
        WriterService writerService = new WriterService();

        System.out.println("--- INICIANDO PROCESO BATCH ---");

        // Envolvemos todo en un try-catch para capturar cualquier error
        // [cite: 1116-1119]
        try {
            // --- 2. EXTRACT ---
            // Llama al servicio de lectura
            System.out.println("Paso 1: Leyendo datos de " + INPUT_FILE_PATH);
            // [!] EDITA ESTO: Elige el método de lectura (.readCsv o .readJson)
            List<InputData> inputData = readerService.readCsv(INPUT_FILE_PATH);

            // --- 3. TRANSFORM ---
            // Pasa los datos de entrada al servicio de procesamiento
            System.out.println("Paso 2: Procesando datos...");
            List<OutputData> outputData = processorService.processData(inputData);

            // --- 4. LOAD ---
            // Pasa los datos procesados al servicio de escritura
            System.out.println("Paso 3: Escribiendo reportes...");
            // [!] EDITA ESTO: Elige los métodos de escritura que quieras
            writerService.writeJson(OUTPUT_JSON_PATH, outputData);
            writerService.writeXml(OUTPUT_XML_PATH, outputData);

            System.out.println("--- PROCESO COMPLETADO ---");
            System.out.println("Reportes generados en " + OUTPUT_JSON_PATH + " y " + OUTPUT_XML_PATH);

        } catch (Exception e) {
            System.err.println("!!! PROCESO FALLIDO: " + e.getMessage());
            e.printStackTrace(); // Imprime el error completo en la consola
        }
    }
}