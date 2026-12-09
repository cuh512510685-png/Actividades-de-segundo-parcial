package com.berserker.roleobject;
import java.util.ArrayList;
import java.util.List;

/** Role Object: una persona puede asumir varios roles independientes. */
public class PruebaRoleObject {
    interface Rol { String ejecutar(); }
    static class RolVendedor implements Rol {
        public String ejecutar() { return "Puede registrar ventas y consultar productos."; }
    }
    static class RolAdministrador implements Rol {
        public String ejecutar() { return "Puede administrar usuarios e inventario."; }
    }
    static class Usuario {
        private final String nombre;
        private final List<Rol> roles = new ArrayList<>();
        Usuario(String nombre) { this.nombre = nombre; }
        void agregarRol(Rol rol) { roles.add(rol); }
        void mostrarPermisos() {
            System.out.println("Usuario: " + nombre);
            roles.forEach(rol -> System.out.println("- " + rol.ejecutar()));
        }
    }
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Leonardo");
        usuario.agregarRol(new RolVendedor());
        usuario.agregarRol(new RolAdministrador());
        usuario.mostrarPermisos();
    }
}