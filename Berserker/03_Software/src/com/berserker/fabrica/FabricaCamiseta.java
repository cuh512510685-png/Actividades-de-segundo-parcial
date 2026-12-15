package com.berserker.fabrica;
import com.berserker.modelo.Camiseta;
import com.berserker.modelo.Prenda;
public class FabricaCamiseta extends FabricaPrendas {
    public Prenda crearPrenda() { return new Camiseta(); }
}