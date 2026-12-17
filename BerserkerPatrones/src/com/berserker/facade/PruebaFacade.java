package com.berserker.facade;

/** Simplifica el proceso de compra ocultando la coordinación de subsistemas. */
public class PruebaFacade {
    static class Inventario { boolean hayExistencia(String codigo, int cantidad) { System.out.println("Inventario: existencia verificada."); return cantidad <= 5; } }
    static class Pago { boolean cobrar(double total) { System.out.println("Pago: cobro de $" + total + " aprobado."); return true; } }
    static class Envio { void programar(String codigo) { System.out.println("Envío: paquete " + codigo + " preparado."); } }
    static class CompraFacade {
        private final Inventario inventario = new Inventario();
        private final Pago pago = new Pago();
        private final Envio envio = new Envio();
        void comprar(String codigo, int cantidad, double total) {
            // Se valida antes de llamar a los subsistemas para no cobrar ni enviar pedidos inválidos.
            if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("El código es obligatorio.");
            if (cantidad < 1) throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
            if (!(total > 0)) throw new IllegalArgumentException("El total debe ser mayor que cero.");
            if (inventario.hayExistencia(codigo, cantidad) && pago.cobrar(total)) {
                envio.programar(codigo);
                System.out.println("Compra finalizada correctamente.");
            } else System.out.println("No fue posible completar la compra.");
        }
    }
    public static void main(String[] args) { new CompraFacade().comprar("BER-SUDADERA-02", 2, 899.80); }
}
