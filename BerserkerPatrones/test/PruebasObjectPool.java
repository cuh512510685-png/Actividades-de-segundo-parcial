package com.berserker.objectpool;

/** Pruebas del Object Pool sin bibliotecas externas. Termina con código 1 si alguna falla. */
public class PruebasObjectPool {
    private static int aprobadas, total;

    private static void comprobar(String caso, boolean condicion) {
        total++;
        if (condicion) aprobadas++;
        System.out.println((condicion ? "PASS " : "FAIL ") + caso);
    }

    private static boolean rechaza(Runnable accion) {
        try { accion.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) {
        var pool = new PruebaObjectPool.PoolBolsas();
        var bolsa = pool.obtener();
        pool.liberar(bolsa);
        comprobar("Rechaza liberar dos veces la misma bolsa", rechaza(() -> pool.liberar(bolsa)));

        var primera = pool.obtener();
        var segunda = pool.obtener();
        comprobar("Reutiliza la bolsa liberada", primera == bolsa);
        comprobar("No entrega la misma bolsa a dos clientes", primera != segunda);

        var ajena = new PruebaObjectPool.BolsaEmpaque(99);
        comprobar("Rechaza una bolsa que no salió del pool", rechaza(() -> pool.liberar(ajena)));

        System.out.println("Aprobadas: " + aprobadas + "/" + total);
        if (aprobadas != total) System.exit(1);
    }
}
