package com.berserker.lazyinitialization;

/** Lazy Initialization: el catálogo se crea hasta que se necesita. */
public class PruebaCargaDiferida {
    static class Catalogo {
        private String datos;
        String obtenerDatos() {
            if (datos == null) {
                System.out.println("Cargando catálogo por primera vez...");
                datos = "Camisetas, sudaderas y pantalones Berserker";
            }
            return datos;
        }
    }
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        System.out.println(catalogo.obtenerDatos());
        System.out.println(catalogo.obtenerDatos());
    }
}