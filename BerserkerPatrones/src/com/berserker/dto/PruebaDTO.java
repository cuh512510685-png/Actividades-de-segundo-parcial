package com.berserker.dto;

/** Demuestra la conversión segura de una entidad a un DTO público. */
public class PruebaDTO {
    // Entidad de dominio: contiene datos internos que no deben exponerse.
    static class Usuario {
        private final String nombre;
        private final String correo;
        private final String contrasena;
        Usuario(String nombre, String correo, String contrasena) {
            this.nombre = nombre; this.correo = correo; this.contrasena = contrasena;
        }
        String getNombre() { return nombre; }
        String getCorreo() { return correo; }
        String getContrasena() { return contrasena; }
    }
    // DTO: solo contiene los campos simples requeridos por la interfaz.
    static class UsuarioDTO {
        private final String nombre;
        private final String correo;
        UsuarioDTO(String nombre, String correo) { this.nombre = nombre; this.correo = correo; }
        String getNombre() { return nombre; }
        String getCorreo() { return correo; }
        String aJson() {
            return "{\"nombre\":\"" + escapar(nombre) + "\",\"correo\":\"" + escapar(correo) + "\"}";
        }
        private String escapar(String valor) { return valor.replace("\\", "\\\\").replace("\"", "\\\""); }
    }
    // Mapper explícito: decide qué información cruza el límite de la aplicación.
    static class UsuarioMapper {
        UsuarioDTO aDTO(Usuario usuario) {
            return new UsuarioDTO(usuario.getNombre(), usuario.getCorreo());
        }
    }
    public static void main(String[] args) {
        Usuario entidad = new Usuario("Ana López", "ana@berserker.mx", "ClavePrivada123");
        UsuarioDTO respuesta = new UsuarioMapper().aDTO(entidad);
        String json = respuesta.aJson();
        System.out.println("Respuesta enviada a la interfaz/API:");
        System.out.println(json);
        if (json.contains(entidad.getContrasena()) || json.contains("contrasena")) {
            throw new IllegalStateException("Error: se expuso un dato sensible.");
        }
        System.out.println("Validación correcta: la contraseña no se expone.");
    }
}
