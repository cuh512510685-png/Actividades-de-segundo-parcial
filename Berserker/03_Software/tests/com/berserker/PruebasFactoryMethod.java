package com.berserker;
import com.berserker.agentes.*;
import com.berserker.fabrica.*;
import com.berserker.flujo.FlujoAgentico;
public class PruebasFactoryMethod {
    private static int ok, total;
    private static void comprobar(String id, boolean c) {
        total++; if (c) ok++;
        System.out.println((c ? "PASS " : "FAIL ") + id);
    }
    private static boolean falla(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }
    public static void main(String[] args) {
        var a = new AgenteAnalizador(); var s = new AgenteSelector(); var v = new AgenteVerificador();
        comprobar("CP01", "camiseta".equals(a.analizar("Quiero una camiseta")));
        comprobar("CP02", "camiseta".equals(a.analizar("una playera")));
        comprobar("CP03", "pantalon".equals(a.analizar("pantalon")));
        comprobar("CP04", "sudadera".equals(a.analizar("SUDADERA")));
        comprobar("CP05", s.seleccionarFabrica("pantalon") instanceof FabricaPantalon);
        comprobar("CP06", "Sudadera deportiva".equals(s.seleccionarFabrica("sudadera").crearPrenda().obtenerNombre()));
        comprobar("CP07", v.verificar(new FabricaCamiseta().crearPrenda()));
        comprobar("CP08", !v.verificar(null));
        comprobar("CP09", new FlujoAgentico().ejecutar("Necesito un pantalón").obtenerPrecio() == 549.0);
        comprobar("CP10", falla(() -> a.analizar("  ")));
        comprobar("CP11", falla(() -> a.analizar(null)));
        comprobar("CP12", falla(() -> new FlujoAgentico().ejecutar("zapatos")));
        comprobar("CP13", falla(() -> s.seleccionarFabrica(null)));
        comprobar("CP14", falla(() -> a.analizar("una camiseta y una sudadera")));
        comprobar("CP15", falla(() -> new FlujoAgentico().ejecutar("sudadera y pantalón")));
        comprobar("CP16", "camiseta".equals(a.analizar("una camiseta tipo playera")));
        System.out.println("Aprobadas: " + ok + "/" + total);
        if (ok != total) System.exit(1);
    }
}