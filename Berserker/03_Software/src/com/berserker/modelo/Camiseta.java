package com.berserker.modelo;
/** Producto concreto: camiseta deportiva. */
public class Camiseta implements Prenda {
    public String obtenerNombre() { return "Camiseta deportiva"; }
    public String obtenerDescripcion() { return "Camiseta ligera para entrenamiento Berserker."; }
    public double obtenerPrecio() { return 399.00; }
}
