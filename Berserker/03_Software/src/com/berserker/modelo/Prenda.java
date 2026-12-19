package com.berserker.modelo;
/** Producto: operaciones comunes de las prendas deportivas. */
public interface Prenda {
    String obtenerNombre();
    String obtenerDescripcion();
    double obtenerPrecio();
    /** Imprime la información de la prenda. */
    default void mostrarDetalles() {
        System.out.println("Prenda: " + obtenerNombre());
        System.out.println("Descripción: " + obtenerDescripcion());
        System.out.printf("Precio: $%.2f MXN%n", obtenerPrecio());
    }
}
