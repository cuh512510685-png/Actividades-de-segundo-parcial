package com.berserker.modelo;
/** Producto concreto: pantalón deportivo. */
public class Pantalon implements Prenda {
    public String obtenerNombre() { return "Pantalón deportivo"; }
    public String obtenerDescripcion() { return "Pantalón flexible para actividad física Berserker."; }
    public double obtenerPrecio() { return 549.00; }
}
