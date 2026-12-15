package com.berserker.fabrica;
import com.berserker.modelo.Prenda;
import com.berserker.modelo.Sudadera;
public class FabricaSudadera extends FabricaPrendas {
    public Prenda crearPrenda() { return new Sudadera(); }
}