package model;

public class PaseoLacustre extends ServicioTuristico {

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = Validacion.texto(tipoEmbarcacion);
    }

    @Override
    public String getTipo() {
        return "Paseo lacustre";
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() + " | Embarcación: " + tipoEmbarcacion;
    }
}
