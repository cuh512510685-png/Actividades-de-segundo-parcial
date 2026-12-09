package com.berserker.adapter;
import java.math.BigDecimal;
import java.math.RoundingMode;

/** Adapter: integra el proveedor de cobro antiguo sin modificarlo. */
public class PruebaAdapter {
    record Pedido(String codigoProducto, int cantidad, BigDecimal total) {}
    interface ProcesadorPago {
        void procesar(Pedido pedido);
    }
    // Proveedor existente: su interfaz usa SKU, unidades y centavos.
    static class SistemaCobroAntiguo {
        void cobrar(String sku, int unidades, long importeCentavos) {
            System.out.println("Proveedor antiguo recibió SKU=" + sku
                    + ", unidades=" + unidades + ", centavos=" + importeCentavos);
        }
    }
    static class PasarelaPagoAdapter implements ProcesadorPago {
        private final SistemaCobroAntiguo proveedor;
        PasarelaPagoAdapter(SistemaCobroAntiguo proveedor) { this.proveedor = proveedor; }
        @Override public void procesar(Pedido pedido) {
            String sku = pedido.codigoProducto().trim().toUpperCase();
            long centavos = pedido.total().movePointRight(2)
                    .setScale(0, RoundingMode.HALF_UP).longValueExact();
            proveedor.cobrar(sku, pedido.cantidad(), centavos);
        }
    }
    // El cliente depende de ProcesadorPago, no de SistemaCobroAntiguo.
    static class ClienteTienda {
        private final ProcesadorPago procesador;
        ClienteTienda(ProcesadorPago procesador) { this.procesador = procesador; }
        void finalizarCompra(Pedido pedido) { procesador.procesar(pedido); }
    }
    public static void main(String[] args) {
        SistemaCobroAntiguo proveedor = new SistemaCobroAntiguo();
        ProcesadorPago adaptador = new PasarelaPagoAdapter(proveedor);
        ClienteTienda cliente = new ClienteTienda(adaptador);
        cliente.finalizarCompra(new Pedido(" ber- camiseta-01 ", 2, new BigDecimal("599.90")));
    }
}