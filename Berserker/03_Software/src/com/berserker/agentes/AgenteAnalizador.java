package com.berserker.agentes;
import java.util.ArrayList;
import java.util.List;
public class AgenteAnalizador {
    public String analizar(String solicitud) {
        if (solicitud == null || solicitud.isBlank())
            throw new IllegalArgumentException("La solicitud no puede estar vacía.");
        String texto = solicitud.toLowerCase();
        List<String> tipos = new ArrayList<>();
        if (texto.contains("camiseta") || texto.contains("playera")) tipos.add("camiseta");
        if (texto.contains("pantalón") || texto.contains("pantalon")) tipos.add("pantalon");
        if (texto.contains("sudadera")) tipos.add("sudadera");
        if (tipos.size() > 1)
            throw new IllegalArgumentException("Solo se acepta una prenda por solicitud. Se detectaron: "
                    + String.join(", ", tipos) + ".");
        return tipos.isEmpty() ? "desconocido" : tipos.get(0);
    }
}