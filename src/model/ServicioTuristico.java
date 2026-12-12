package model;

public class ServicioTuristico implements Registrable {

    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void mostrarInformacion() {
        System.out.println(mostrarResumen());
    }

    @Override
    public String mostrarResumen() {
        return nombre + " | Duración: " + duracionHoras + " h";
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
