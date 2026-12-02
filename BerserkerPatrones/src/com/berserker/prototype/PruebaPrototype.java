package com.berserker.prototype;
import java.util.ArrayList;
import java.util.List;

/** Prototype: crea prendas nuevas copiando un prototipo configurado. */
public class PruebaPrototype {
    interface PrototipoPrenda { PrototipoPrenda clonar(); }
    static class Camiseta implements PrototipoPrenda {
        String modelo; List<String> detalles;
        Camiseta(String modelo, List<String> detalles) {
            this.modelo = modelo; this.detalles = new ArrayList<>(detalles);
        }
        public PrototipoPrenda clonar() { return new Camiseta(modelo, detalles); }
        void agregarDetalle(String detalle) { detalles.add(detalle); }
        public String toString() { return modelo + " " + detalles; }
    }
    public static void main(String[] args) {
        Camiseta prototipo = new Camiseta("Berserker Pro", List.of("negra", "talla M"));
        Camiseta copia = (Camiseta) prototipo.clonar();
        copia.agregarDetalle("edición personalizada");
        System.out.println("Prototipo: " + prototipo);
        System.out.println("Copia: " + copia);
    }
}