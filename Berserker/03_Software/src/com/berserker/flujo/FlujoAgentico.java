package com.berserker.flujo;
import com.berserker.agentes.*;
import com.berserker.fabrica.FabricaPrendas;
import com.berserker.modelo.Prenda;
public class FlujoAgentico {
    private final AgenteAnalizador analizador = new AgenteAnalizador();
    private final AgenteSelector selector = new AgenteSelector();
    private final AgenteVerificador verificador = new AgenteVerificador();
    public Prenda ejecutar(String solicitud) {
        System.out.println("[Agente 1] Analizando solicitud...");
        String tipo = analizador.analizar(solicitud);
        System.out.println("[Agente 1] Tipo detectado: " + tipo);
        System.out.println("[Agente 2] Seleccionando fábrica...");
        FabricaPrendas fabrica = selector.seleccionarFabrica(tipo);
        System.out.println("[Factory Method] Creando producto...");
        Prenda prenda = fabrica.crearPrenda();
        System.out.println("[Agente 3] Verificando producto...");
        if (!verificador.verificar(prenda)) throw new IllegalStateException("Producto no válido.");
        System.out.println("[Agente 3] Producto verificado correctamente.");
        return prenda;
    }
}