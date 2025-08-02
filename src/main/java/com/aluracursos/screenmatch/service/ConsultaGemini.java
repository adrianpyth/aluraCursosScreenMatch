package com.aluracursos.screenmatch.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service // ← Esto SÍ va aquí
public class ConsultaGemini {

    private final Client cliente;

    public ConsultaGemini(@Value("${gemini.api.key}") String apiKey) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException("La API Key de Gemini no está configurada.");
        }
        this.cliente = new Client.Builder().apiKey(apiKey).build();
    }

    public String obtenerTraduccion(String texto) {
        String modelo = "gemini-1.5-flash";
        String prompt = "Traduce el siguiente texto al español: " + texto;

        try {
            GenerateContentResponse respuesta = cliente.models.generateContent(modelo, prompt, null);
            if (!respuesta.text().isEmpty()) {
                return respuesta.text();
            }
        } catch (Exception e) {
            System.err.println("Error al llamar a la API de Gemini para traducción: " + e.getMessage());
        }
        return "No se pudo traducir.";
    }
}
