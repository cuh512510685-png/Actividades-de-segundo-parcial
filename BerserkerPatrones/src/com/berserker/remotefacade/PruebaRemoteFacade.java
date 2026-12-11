package com.berserker.remotefacade;

/** Fachada remota que reduce los intercambios entre una interfaz y varios servicios. */
public class PruebaRemoteFacade {
    static class Inventario { String consultar(String codigo) { return "Existencia de " + codigo + ": 8 unidades"; } }
    static class Precios { double consultar(String codigo) { return 349.90; } }
    static class Pedidos { String crear(String codigo, int cantidad) { return "Pedido confirmado: " + cantidad + " x " + codigo; } }
    // Simula el punto de entrada remoto que una API expondría.
    static class TiendaRemotaFacade {
        private final Inventario inventario = new Inventario();
        private final Precios precios = new Precios();
        private final Pedidos pedidos = new Pedidos();
        String consultarProductoYComprar(String codigo, int cantidad) {
            String existencia = inventario.consultar(codigo);
            double precio = precios.consultar(codigo);
            if (cantidad < 1) return "La cantidad debe ser mayor que cero.";
            return existencia + "\nPrecio unitario: $" + precio + "\n" + pedidos.crear(codigo, cantidad);
        }
    }
    public static void main(String[] args) {
        TiendaRemotaFacade api = new TiendaRemotaFacade();
        System.out.println("Respuesta de la fachada remota:");
        System.out.println(api.consultarProductoYComprar("BER-CAMISETA-01", 2));
    }
}
