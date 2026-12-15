package com.berserker.agentes;
import com.berserker.fabrica.*;
import java.util.Map;
import java.util.function.Supplier;
public class AgenteSelector {
    private static final Map<String, Supplier<FabricaPrendas>> FABRICAS = Map.of(
            "camiseta", FabricaCamiseta::new,
            "pantalon", FabricaPantalon::new,
            "sudadera", FabricaSudadera::new);
    public FabricaPrendas seleccionarFabrica(String tipo) {
        Supplier<FabricaPrendas> fabrica = tipo == null ? null : FABRICAS.get(tipo);
        if (fabrica == null) throw new IllegalArgumentException("Prenda no disponible: " + tipo);
        return fabrica.get();
    }
}