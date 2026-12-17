package com.berserker.facade;

/** Pruebas de validación de la compra sin bibliotecas externas. Termina con código 1 si alguna falla. */
public class PruebasFacade {
    private static int aprobadas, total;

    private static void comprobar(String caso, boolean condicion) {
        total++;
        if (condicion) aprobadas++;
        System.out.println((condicion ? "PASS " : "FAIL ") + caso);
    }

    private static boolean rechaza(String codigo, int cantidad, double importe) {
        try {
            new PruebaFacade.CompraFacade().comprar(codigo, cantidad, importe);
            return false;
        } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) {
        comprobar("Acepta el límite inferior válido (1 pieza)", !rechaza("BER-01", 1, 449.90));
        comprobar("Rechaza cantidad cero", rechaza("BER-01", 0, 449.90));
        comprobar("Rechaza cantidad negativa", rechaza("BER-01", -3, 449.90));
        comprobar("Rechaza total cero", rechaza("BER-01", 1, 0));
        comprobar("Rechaza total negativo", rechaza("BER-01", 1, -500));
        comprobar("Rechaza código vacío", rechaza("  ", 1, 449.90));

        System.out.println("Aprobadas: " + aprobadas + "/" + total);
        if (aprobadas != total) System.exit(1);
    }
}
