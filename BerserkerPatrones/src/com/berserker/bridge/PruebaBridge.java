package com.berserker.bridge;

/** Separa el tipo de aviso de su canal de envío. */
public class PruebaBridge {
    interface CanalEnvio { void enviar(String destino, String mensaje); }
    static class CanalCorreo implements CanalEnvio { public void enviar(String destino, String mensaje) { System.out.println("Correo a " + destino + ": " + mensaje); } }
    static class CanalSMS implements CanalEnvio { public void enviar(String destino, String mensaje) { System.out.println("SMS a " + destino + ": " + mensaje); } }
    static abstract class Notificacion {
        protected final CanalEnvio canal;
        Notificacion(CanalEnvio canal) { this.canal = canal; }
        abstract void enviar(String destino);
    }
    static class AvisoPedido extends Notificacion {
        AvisoPedido(CanalEnvio canal) { super(canal); }
        void enviar(String destino) { canal.enviar(destino, "El pedido Berserker fue confirmado."); }
    }
    static class AvisoPromocion extends Notificacion {
        AvisoPromocion(CanalEnvio canal) { super(canal); }
        void enviar(String destino) { canal.enviar(destino, "Nueva colección deportiva disponible."); }
    }
    public static void main(String[] args) {
        new AvisoPedido(new CanalCorreo()).enviar("cliente@correo.mx");
        new AvisoPromocion(new CanalSMS()).enviar("7710000000");
    }
}
