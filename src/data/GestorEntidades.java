package data;

import java.util.ArrayList;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.Registrable;
import model.RutaGastronomica;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {

        entidades = new ArrayList<>();

        entidades.add(new RutaGastronomica(
                "Sabores de Puerto Varas",
                3,
                5));

        entidades.add(new RutaGastronomica(
                "Ruta de la Cerveza Artesanal",
                4,
                4));

        entidades.add(new PaseoLacustre(
                "Navegación Lago Llanquihue",
                2,
                "Catamarán"));

        entidades.add(new PaseoLacustre(
                "Travesía Isla de los Alerces",
                5,
                "Lancha"));

        entidades.add(new ExcursionCultural(
                "Iglesia de Achao",
                2,
                "Achao"));

        entidades.add(new ExcursionCultural(
                "Museo Colonial Alemán",
                3,
                "Frutillar"));
    }

    // Permite agregar nuevas entidades desde la GUI
    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public String obtenerServicios() {
        StringBuilder lista = new StringBuilder();

        for (Registrable entidad : entidades) {
            if (entidad instanceof RutaGastronomica) {
                lista.append("Ruta gastronómica");
            } else if (entidad instanceof PaseoLacustre) {
                lista.append("Paseo lacustre");
            } else if (entidad instanceof ExcursionCultural) {
                lista.append("Excursión cultural");
            } else {
                lista.append("Otro registro");
            }
            lista.append(" - ").append(entidad.mostrarResumen()).append("\n\n");
        }
        return lista.toString();
    }
}
