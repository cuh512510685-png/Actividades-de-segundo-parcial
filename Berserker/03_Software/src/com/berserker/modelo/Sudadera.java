package com.berserker.modelo;
/** Producto concreto: sudadera deportiva. */
public class Sudadera implements Prenda {
    public String obtenerNombre() { return "Sudadera deportiva"; }
    public String obtenerDescripcion() { return "Sudadera cómoda para calentamiento Berserker."; }
    public double obtenerPrecio() { return 699.00; }
}
