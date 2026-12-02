package com.berserker.simplefactory;

/** Simple Factory: concentra la selección de la clase concreta. */
public class PruebaFabricaSimple {
    interface Prenda { String descripcion(); }
    static class Camiseta implements Prenda { public String descripcion() { return "Camiseta deportiva"; } }
    static class Sudadera implements Prenda { public String descripcion() { return "Sudadera deportiva"; } }
    static class FabricaPrendas {
        static Prenda crear(String tipo) {
            return switch (tipo.toLowerCase()) {
                case "camiseta" -> new Camiseta();
                case "sudadera" -> new Sudadera();
                default -> throw new IllegalArgumentException("Tipo de prenda no válido: " + tipo);
            };
        }
    }
    public static void main(String[] args) {
        System.out.println(FabricaPrendas.crear("camiseta").descripcion());
        System.out.println(FabricaPrendas.crear("sudadera").descripcion());
    }
}