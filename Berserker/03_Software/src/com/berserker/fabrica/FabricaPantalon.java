package com.berserker.fabrica;
import com.berserker.modelo.Pantalon;
import com.berserker.modelo.Prenda;
public class FabricaPantalon extends FabricaPrendas {
    public Prenda crearPrenda() { return new Pantalon(); }
}