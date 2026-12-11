package com.berserker.flyweight;

import java.util.HashMap;
import java.util.Map;

/** Comparte características repetidas de prendas y conserva fuera el stock variable. */
public class PruebaFlyweight {
    // Estado intrínseco compartido: modelo, color y talla.
    static class ModeloPrenda {
        private final String modelo, color, talla;
        ModeloPrenda(String modelo, String color, String talla) { this.modelo = modelo; this.color = color; this.talla = talla; }
        void mostrar(int existencias, String sucursal) {
            System.out.println(modelo + " | " + color + " | talla " + talla + " | stock " + existencias + " | " + sucursal);
        }
    }
    static class FabricaModelos {
        private final Map<String, ModeloPrenda> modelos = new HashMap<>();
        ModeloPrenda obtener(String modelo, String color, String talla) {
            String clave = modelo + "-" + color + "-" + talla;
            return modelos.computeIfAbsent(clave, k -> new ModeloPrenda(modelo, color, talla));
        }
        int cantidadCompartida() { return modelos.size(); }
    }
    // Estado extrínseco: existencias y sucursal, distinto en cada registro.
    static class RegistroInventario {
        private final ModeloPrenda modelo;
        private final int existencias;
        private final String sucursal;
        RegistroInventario(ModeloPrenda modelo, int existencias, String sucursal) { this.modelo = modelo; this.existencias = existencias; this.sucursal = sucursal; }
        void mostrar() { modelo.mostrar(existencias, sucursal); }
    }
    public static void main(String[] args) {
        FabricaModelos fabrica = new FabricaModelos();
        ModeloPrenda camiseta1 = fabrica.obtener("Camiseta deportiva", "Negro", "M");
        ModeloPrenda camiseta2 = fabrica.obtener("Camiseta deportiva", "Negro", "M");
        new RegistroInventario(camiseta1, 12, "Pachuca").mostrar();
        new RegistroInventario(camiseta2, 5, "Apan").mostrar();
        System.out.println("¿Se comparte el objeto? " + (camiseta1 == camiseta2));
        System.out.println("Modelos almacenados: " + fabrica.cantidadCompartida());
    }
}
