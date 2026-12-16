package model;

public class ExcursionCultural extends ServicioTuristico {

    private String lugarHistorico;

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        setLugarHistorico(lugarHistorico);
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = Validacion.texto(lugarHistorico);
    }

    @Override
    public String getTipo() {
        return "Excursión cultural";
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() + " | Lugar histórico: " + lugarHistorico;
    }
}
