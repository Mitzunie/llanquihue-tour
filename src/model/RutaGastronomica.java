package model;

import model.Validacion.DatoInvalidoException;

public class RutaGastronomica extends ServicioTuristico {

    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        setNumeroDeParadas(numeroDeParadas);
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        if (numeroDeParadas <= 0) {
            throw new DatoInvalidoException("Ingresa al menos una parada.");
        }
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public String getTipo() {
        return "Ruta gastronómica";
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() + " | Paradas: " + numeroDeParadas;
    }
}
