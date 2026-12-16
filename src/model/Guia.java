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
        if (!telefono.replace(" ", "").matches("[+]?[0-9]{7,15}")) {
            throw new DatoInvalidoException("Ingresa un teléfono de 7 a 15 dígitos.");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " - Tel: " + telefono;
    }
}
