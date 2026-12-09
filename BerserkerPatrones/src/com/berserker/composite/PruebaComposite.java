package com.berserker.composite;
import java.util.ArrayList;
import java.util.List;

/** Composite: trata productos y paquetes mediante la misma interfaz. */
public class PruebaComposite {
    interface ElementoCatalogo {
        String nombre();
        double precio();
    }
    static class Producto implements ElementoCatalogo {
        private final String nombre; private final double precio;
        Producto(String nombre, double precio) { this.nombre = nombre; this.precio = precio; }
        public String nombre() { return nombre; }
        public double precio() { return precio; }
    }
    static class PaquetePrendas implements ElementoCatalogo {
        private final String nombre;
        private final List<ElementoCatalogo> elementos = new ArrayList<>();
        PaquetePrendas(String nombre) { this.nombre = nombre; }
        void agregar(ElementoCatalogo elemento) { elementos.add(elemento); }
        public String nombre() { return nombre; }
        public double precio() { return elementos.stream().mapToDouble(ElementoCatalogo::precio).sum(); }
    }
    public static void main(String[] args) {
        PaquetePrendas conjunto = new PaquetePrendas("Conjunto entrenamiento");
        conjunto.agregar(new Producto("Camiseta", 299));
        conjunto.agregar(new Producto("Pantalón", 449));
        PaquetePrendas paqueteCompleto = new PaquetePrendas("Paquete Berserker");
        paqueteCompleto.agregar(conjunto);
        paqueteCompleto.agregar(new Producto("Botella", 99));
        System.out.printf("%s: $%.2f%n", paqueteCompleto.nombre(), paqueteCompleto.precio());
    }
}