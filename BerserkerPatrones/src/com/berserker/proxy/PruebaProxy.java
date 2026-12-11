package com.berserker.proxy;

/** Proxy de protección y carga diferida para un reporte de ventas. */
public class PruebaProxy {
    interface Reporte { void mostrar(); }
    static class ReporteVentas implements Reporte {
        ReporteVentas() { System.out.println("Reporte real: datos cargados desde el sistema."); }
        public void mostrar() { System.out.println("Ventas del mes: $24,500.00"); }
    }
    static class ReporteProxy implements Reporte {
        private final boolean autorizado;
        private ReporteVentas reporte;
        ReporteProxy(boolean autorizado) { this.autorizado = autorizado; }
        public void mostrar() {
            if (!autorizado) { System.out.println("Acceso denegado al reporte."); return; }
            if (reporte == null) reporte = new ReporteVentas();
            reporte.mostrar();
        }
    }
    public static void main(String[] args) {
        System.out.println("Usuario sin permisos:"); new ReporteProxy(false).mostrar();
        System.out.println("Administrador autorizado:"); Reporte proxy = new ReporteProxy(true); proxy.mostrar(); proxy.mostrar();
    }
}
