package com.berserker.businessdelegate;

/** Business Delegate: el cliente no conoce el servicio concreto de negocio. */
public class PruebaBusinessDelegate {
    interface ServicioPedidos { String enviarPedido(String codigo); }
    static class ServicioPedidosLocal implements ServicioPedidos {
        public String enviarPedido(String codigo) { return "Pedido " + codigo + " enviado al almacén."; }
    }
    static class ServicioPedidosAlterno implements ServicioPedidos {
        public String enviarPedido(String codigo) { return "Pedido " + codigo + " enviado al servicio alterno."; }
    }
    static class DelegadoPedidos {
        private final ServicioPedidos servicio;
        DelegadoPedidos(boolean usarAlterno) {
            servicio = usarAlterno ? new ServicioPedidosAlterno() : new ServicioPedidosLocal();
        }
        String procesar(String codigo) { return servicio.enviarPedido(codigo); }
    }
    static class ClienteWeb {
        private final DelegadoPedidos delegado;
        ClienteWeb(DelegadoPedidos delegado) { this.delegado = delegado; }
        void confirmar(String codigo) { System.out.println(delegado.procesar(codigo)); }
    }
    public static void main(String[] args) {
        new ClienteWeb(new DelegadoPedidos(false)).confirmar("BER-2026-15");
    }
}