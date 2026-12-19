package model;

import model.Validacion.DatoInvalidoException;

public abstract class ServicioTuristico implements Registrable {

    private String nombre;
    private int duracionHoras;
    private Guia guia;

    public ServicioTuristico(String nombre, int duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    // El formulario y el archivo usan los mismos tipos de servicio.
    public static ServicioTuristico crear(String tipo, String nombre, int horas, String detalle) {
        switch (tipo) {
            case "RUTA":
                return new RutaGastronomica(nombre, horas, Integer.parseInt(detalle));
            case "PASEO":
                return new PaseoLacustre(nombre, horas, detalle);
            case "EXCURSION":
                return new ExcursionCultural(nombre, horas, detalle);
            default:
                throw new DatoInvalidoException("Tipo desconocido.");
        }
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

    public void setGuia(String nombre) {
        guia = new Guia(nombre);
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
