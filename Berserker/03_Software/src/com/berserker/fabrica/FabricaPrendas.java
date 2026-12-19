package com.berserker.fabrica;
import com.berserker.modelo.Prenda;
/** Creador abstracto del patrón Factory Method. */
public abstract class FabricaPrendas {
    /** Las fábricas hijas deciden qué producto concreto crear. */
    public abstract Prenda crearPrenda();
    /** Operación común que utiliza el método de fábrica. */
    public void procesarSolicitud() {
        Prenda prenda = crearPrenda();
        System.out.println("Solicitud procesada por Berserker:");
        prenda.mostrarDetalles();
    }
}
