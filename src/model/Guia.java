package model;

public class Guia {

    private String nombre;
    private String telefono;

    public Guia(String nombre, String telefono) {
        setNombre(nombre);
        setTelefono(telefono);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = Validacion.texto(nombre);
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        telefono = Validacion.texto(telefono);
        String numero = telefono.replace(" ", "");
        if (numero.startsWith("+")) {
            numero = numero.substring(1);
        }
        if (numero.length() < 7 || numero.length() > 15) {
            throw new DatoInvalidoException("Ingresa un teléfono de 7 a 15 dígitos.");
        }
        for (int i = 0; i < numero.length(); i++) {
            if (!Character.isDigit(numero.charAt(i))) {
                throw new DatoInvalidoException("El teléfono debe contener números.");
            }
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " - Tel: " + telefono;
    }
}
