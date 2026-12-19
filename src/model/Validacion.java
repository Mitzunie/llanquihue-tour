package model;

public class Validacion {
    public static class DatoInvalidoException extends IllegalArgumentException {
        public DatoInvalidoException(String mensaje) {
            super(mensaje);
        }
    }

    public static String texto(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new DatoInvalidoException("Completa todos los campos.");
        }
        // El archivo usa punto y coma para separar los datos.
        if (valor.contains(";") || valor.contains("\n") || valor.contains("\r")) {
            throw new DatoInvalidoException("Evita el punto y coma y los saltos de línea.");
        }
        return valor.trim();
    }
}
