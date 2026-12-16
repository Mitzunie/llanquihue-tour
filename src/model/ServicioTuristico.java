package model;

public abstract class ServicioTuristico implements Registrable {

    private String nombre;
    private int duracionHoras;
    private Guia guia;

    public ServicioTuristico(String nombre, int duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setNombre(String nombre) {
        this.nombre = Validacion.texto(nombre);
    }

    public void setDuracionHoras(int duracionHoras) {
        if (duracionHoras <= 0) {
            throw new DatoInvalidoException("La duración debe ser mayor que cero.");
        }
        this.duracionHoras = duracionHoras;
    }

    public Guia getGuia() {
        return guia;
    }

    public void setGuia(String nombre, String telefono) {
        guia = new Guia(nombre, telefono);
    }

    public abstract String getTipo();

    @Override
    public String mostrarResumen() {
        String resumen = getTipo() + " - " + nombre + " | Duración: " + duracionHoras + " h";
        if (guia != null) {
            resumen += " | Guía: " + guia;
        }
        return resumen;
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
