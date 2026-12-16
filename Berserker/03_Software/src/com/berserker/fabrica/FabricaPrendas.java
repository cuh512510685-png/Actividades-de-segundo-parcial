package com.berserker.fabrica;
import com.berserker.modelo.Prenda;
public abstract class FabricaPrendas {
    public abstract Prenda crearPrenda();
    public void procesarSolicitud() {
        Prenda prenda = crearPrenda();
        System.out.println("Solicitud procesada por Berserker:");
        prenda.mostrarDetalles();
    }
}