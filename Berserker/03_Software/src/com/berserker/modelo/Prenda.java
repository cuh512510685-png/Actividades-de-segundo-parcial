package com.berserker.modelo;
public interface Prenda {
    String obtenerNombre();
    String obtenerDescripcion();
    double obtenerPrecio();
    default void mostrarDetalles() {
        System.out.println("Prenda: " + obtenerNombre());
        System.out.println("Descripción: " + obtenerDescripcion());
        System.out.printf("Precio: $%.2f MXN%n", obtenerPrecio());
    }
}