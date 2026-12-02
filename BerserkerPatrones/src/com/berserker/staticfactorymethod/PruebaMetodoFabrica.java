package com.berserker.staticfactorymethod;

/** Static Factory Method: método estático con nombre para construir objetos. */
public class PruebaMetodoFabrica {
    static class Prenda {
        final String tipo; final int precio;
        private Prenda(String tipo, int precio) { this.tipo = tipo; this.precio = precio; }
        static Prenda camiseta(int precio) { return new Prenda("Camiseta", precio); }
        static Prenda sudadera(int precio) { return new Prenda("Sudadera", precio); }
        public String toString() { return tipo + " - $" + precio; }
    }
    public static void main(String[] args) {
        System.out.println(Prenda.camiseta(299));
        System.out.println(Prenda.sudadera(599));
    }
}