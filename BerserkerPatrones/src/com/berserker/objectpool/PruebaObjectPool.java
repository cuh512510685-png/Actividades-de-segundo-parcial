package com.berserker.objectpool;
import java.util.ArrayDeque;
import java.util.Queue;

/** Object Pool: reutiliza objetos en lugar de crearlos continuamente. */
public class PruebaObjectPool {
    static class BolsaEmpaque {
        private final int numero;
        BolsaEmpaque(int numero) { this.numero = numero; }
        public String toString() { return "Bolsa de empaque #" + numero; }
    }
    static class PoolBolsas {
        private final Queue<BolsaEmpaque> disponibles = new ArrayDeque<>();
        private int siguiente = 1;
        BolsaEmpaque obtener() {
            return disponibles.isEmpty() ? new BolsaEmpaque(siguiente++) : disponibles.remove();
        }
        void liberar(BolsaEmpaque bolsa) { disponibles.add(bolsa); }
    }
    public static void main(String[] args) {
        PoolBolsas pool = new PoolBolsas();
        BolsaEmpaque primera = pool.obtener();
        pool.liberar(primera);
        BolsaEmpaque reutilizada = pool.obtener();
        System.out.println(primera == reutilizada ? "Objeto reutilizado: " + reutilizada : "Objeto nuevo");
    }
}