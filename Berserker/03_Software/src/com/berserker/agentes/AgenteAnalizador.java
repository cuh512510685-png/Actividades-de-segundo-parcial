package com.berserker.agentes;
public class AgenteAnalizador {
    public String analizar(String solicitud) {
        if (solicitud == null || solicitud.isBlank())
            throw new IllegalArgumentException("La solicitud no puede estar vacía.");
        String texto = solicitud.toLowerCase();
        if (texto.contains("camiseta") || texto.contains("playera")) return "camiseta";
        if (texto.contains("pantalón") || texto.contains("pantalon")) return "pantalon";
        if (texto.contains("sudadera")) return "sudadera";
        return "desconocido";
    }
}