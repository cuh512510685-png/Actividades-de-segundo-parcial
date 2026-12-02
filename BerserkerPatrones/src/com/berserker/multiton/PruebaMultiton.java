package com.berserker.multiton;
import java.util.HashMap;
import java.util.Map;

/** Multiton: mantiene una instancia por cada clave definida. */
public class PruebaMultiton {
    static class ConfiguracionTienda {
        private static final Map<String, ConfiguracionTienda> INSTANCIAS = new HashMap<>();
        private final String sucursal;
        private ConfiguracionTienda(String sucursal) { this.sucursal = sucursal; }
        static ConfiguracionTienda obtener(String sucursal) {
            return INSTANCIAS.computeIfAbsent(sucursal, ConfiguracionTienda::new);
        }
        public String toString() { return "Configuración " + sucursal; }
    }
    public static void main(String[] args) {
        var pachuca = ConfiguracionTienda.obtener("Pachuca");
        var tulancingo = ConfiguracionTienda.obtener("Tulancingo");
        System.out.println(pachuca);
        System.out.println(tulancingo);
        System.out.println("Misma instancia: " + (pachuca == ConfiguracionTienda.obtener("Pachuca")));
    }
}