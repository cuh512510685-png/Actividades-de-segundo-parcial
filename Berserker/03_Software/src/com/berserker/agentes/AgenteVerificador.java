package com.berserker.agentes;
import com.berserker.modelo.Prenda;
public class AgenteVerificador {
    public boolean verificar(Prenda prenda) {
        return prenda != null && prenda.obtenerNombre() != null
                && !prenda.obtenerNombre().isBlank() && prenda.obtenerPrecio() > 0;
    }
}