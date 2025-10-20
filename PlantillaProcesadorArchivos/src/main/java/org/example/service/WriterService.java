package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * PLANTILLA - Servicio de ESCRITURA (Load).
 * Contiene todos los métodos para escribir datos en diferentes archivos.
 */
public class WriterService {
    private static final Logger LOGGER = Logger.getLogger(WriterService.class.getName());

    /**
     * Escribe cualquier objeto (ej. una Lista) a un archivo JSON formateado ("pretty-print").
     * [cite: 441, 448-451]
     */
    public void writeJson(String filePath, Object data) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            // Habilita el "pretty print" para que el JSON sea legible
            objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

            // Escribe el objeto 'data' en el archivo 'filePath'
            objectMapper.writeValue(new File(filePath), data);

            LOGGER.info("Archivo JSON escrito exitosamente en: " + filePath);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error al escribir JSON: " + filePath, e);
        }
    }

    /**
     * Escribe cualquier objeto (ej. una Lista) a un archivo XML formateado ("pretty-print").
     * [cite: 420-421]
     */
    public void writeXml(String filePath, Object data) {
        try {
            XmlMapper xmlMapper = new XmlMapper();
            // Habilita el "pretty print" para que el XML sea legible
            xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);

            // Escribe el objeto 'data' en el archivo 'filePath'
            xmlMapper.writeValue(new File(filePath), data);

            LOGGER.info("Archivo XML escrito exitosamente en: " + filePath);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error al escribir XML: " + filePath, e);
        }
    }
}