package model;

public class Guia {

    private String nombre;

    public Guia(String nombre) {
        setNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = Validacion.texto(nombre);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
