package com.berserker.test;

/**
 * Lista de comprobación manual para los ocho ejemplos.
 * Ejecutar las clases indicadas desde el README y comprobar las salidas descritas.
 * No requiere bibliotecas externas.
 */
public class PruebasPatrones {
    public static void main(String[] args) {
        System.out.println("PRUEBAS DE ACEPTACIÓN - BERSERKER");
        System.out.println("1. Prototype: la copia agrega un detalle sin modificar el prototipo.");
        System.out.println("2. Dependency Injection: el servicio consulta el repositorio inyectado.");
        System.out.println("3. Static Factory Method: los métodos camiseta y sudadera crean prendas.");
        System.out.println("4. Simple Factory: se crean camiseta y sudadera; un tipo desconocido se rechaza.");
        System.out.println("5. Object Pool: la bolsa liberada vuelve a entregarse.");
        System.out.println("6. Lazy Initialization: el catálogo se carga una sola vez.");
        System.out.println("7. Multiton: la misma sucursal recupera la misma instancia.");
        System.out.println("8. Service Locator: se obtiene el servicio de ventas registrado.");
        System.out.println("Ejecutar las ocho clases de ejemplo para completar la comprobación funcional.");
    }
}