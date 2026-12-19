package com.berserker.app;
import com.berserker.flujo.FlujoAgentico;
import com.berserker.modelo.Prenda;
import java.util.Scanner;
/** Punto de entrada de la aplicación de consola Berserker. */
public class Aplicacion {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.println("=== BERSERKER | FÁBRICA DE PRENDAS ===");
            System.out.println("Prendas: camiseta, pantalón o sudadera");
            System.out.print("¿Qué prenda desea el cliente? ");
            String solicitud = teclado.hasNextLine() ? teclado.nextLine() : "";
            try {
                Prenda resultado = new FlujoAgentico().ejecutar(solicitud);
                System.out.println("\n=== RESULTADO ===");
                resultado.mostrarDetalles();
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("No fue posible completar la solicitud: " + error.getMessage());
            }
        }
    }
}
