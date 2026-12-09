package com.berserker.extensionobject;
import java.util.HashMap;
import java.util.Map;

/** Extension Object: añade capacidades opcionales sin cambiar la clase principal. */
public class PruebaExtensionObject {
    interface ExtensionPrenda { String informacion(); }
    static class ExtensionGarantia implements ExtensionPrenda {
        public String informacion() { return "Garantía de 12 meses."; }
    }
    static class ExtensionCuidado implements ExtensionPrenda {
        public String informacion() { return "Lavar con agua fría y secar a la sombra."; }
    }
    static class Prenda {
        private final String nombre;
        private final Map<Class<?>, ExtensionPrenda> extensiones = new HashMap<>();
        Prenda(String nombre) { this.nombre = nombre; }
        <T extends ExtensionPrenda> void agregarExtension(Class<T> tipo, T extension) {
            extensiones.put(tipo, extension);
        }
        <T extends ExtensionPrenda> T obtenerExtension(Class<T> tipo) {
            return tipo.cast(extensiones.get(tipo));
        }
        String nombre() { return nombre; }
    }
    public static void main(String[] args) {
        Prenda camiseta = new Prenda("Camiseta Berserker");
        camiseta.agregarExtension(ExtensionGarantia.class, new ExtensionGarantia());
        camiseta.agregarExtension(ExtensionCuidado.class, new ExtensionCuidado());
        System.out.println(camiseta.nombre());
        System.out.println(camiseta.obtenerExtension(ExtensionGarantia.class).informacion());
        System.out.println(camiseta.obtenerExtension(ExtensionCuidado.class).informacion());
    }
}