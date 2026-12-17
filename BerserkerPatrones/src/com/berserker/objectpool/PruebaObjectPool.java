package com.berserker.objectpool;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/** Object Pool: reutiliza objetos en lugar de crearlos continuamente. */
public class PruebaObjectPool {
    static class BolsaEmpaque {
        private final int numero;
        BolsaEmpaque(int numero) { this.numero = numero; }
        public String toString() { return "Bolsa de empaque #" + numero; }
    }
    static class PoolBolsas {
        private final Queue<BolsaEmpaque> disponibles = new ArrayDeque<>();
        private final Set<BolsaEmpaque> prestadas = new HashSet<>();
        private int siguiente = 1;
        BolsaEmpaque obtener() {
            BolsaEmpaque bolsa = disponibles.isEmpty() ? new BolsaEmpaque(siguiente++) : disponibles.remove();
            prestadas.add(bolsa);
            return bolsa;
        }
        /** Solo acepta bolsas prestadas por este pool; evita entregar la misma a dos clientes. */
        void liberar(BolsaEmpaque bolsa) {
            if (!prestadas.remove(bolsa)) {
                throw new IllegalArgumentException("La bolsa no está en préstamo: " + bolsa);
            }
            disponibles.add(bolsa);
        }
    }
    public static void main(String[] args) {
        PoolBolsas pool = new PoolBolsas();
        BolsaEmpaque primera = pool.obtener();
        pool.liberar(primera);
        BolsaEmpaque reutilizada = pool.obtener();
        System.out.println(primera == reutilizada ? "Objeto reutilizado: " + reutilizada : "Objeto nuevo");
    }
}