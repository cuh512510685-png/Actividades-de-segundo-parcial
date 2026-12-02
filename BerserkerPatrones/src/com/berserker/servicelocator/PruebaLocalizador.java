package com.berserker.servicelocator;
import java.util.HashMap;
import java.util.Map;

/** Service Locator: centraliza la localización de servicios registrados. */
public class PruebaLocalizador {
    interface ServicioVentas { String registrarVenta(String producto); }
    static class ServicioVentasBerserker implements ServicioVentas {
        public String registrarVenta(String producto) { return "Venta registrada: " + producto; }
    }
    static class LocalizadorServicios {
        private static final Map<Class<?>, Object> SERVICIOS = new HashMap<>();
        static <T> void registrar(Class<T> tipo, T servicio) { SERVICIOS.put(tipo, servicio); }
        static <T> T obtener(Class<T> tipo) { return tipo.cast(SERVICIOS.get(tipo)); }
    }
    public static void main(String[] args) {
        LocalizadorServicios.registrar(ServicioVentas.class, new ServicioVentasBerserker());
        ServicioVentas ventas = LocalizadorServicios.obtener(ServicioVentas.class);
        System.out.println(ventas.registrarVenta("Sudadera deportiva"));
    }
}