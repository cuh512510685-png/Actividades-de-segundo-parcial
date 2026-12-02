package com.berserker.dependencyinjection;

/** Inyección de dependencias por constructor. */
public class PruebaInyeccion {
    interface RepositorioPrendas { String buscar(String codigo); }
    static class RepositorioMemoria implements RepositorioPrendas {
        public String buscar(String codigo) { return "Camiseta deportiva " + codigo; }
    }
    static class ServicioInventario {
        private final RepositorioPrendas repositorio;
        ServicioInventario(RepositorioPrendas repositorio) { this.repositorio = repositorio; }
        String consultar(String codigo) { return repositorio.buscar(codigo); }
    }
    public static void main(String[] args) {
        ServicioInventario servicio = new ServicioInventario(new RepositorioMemoria());
        System.out.println(servicio.consultar("BER-01"));
    }
}