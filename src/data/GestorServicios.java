package data;

import model.Registrable;
import model.ServicioTuristico;
import java.io.IOException;
import java.util.ArrayList;

public class GestorServicios {
    private final ArchivoServicios archivo = new ArchivoServicios();
    private ArrayList<Registrable> servicios = new ArrayList<>();

    public void cargarServicios() throws IOException {
        servicios = archivo.cargarServicios();
    }

    public void agregarEntidad(ServicioTuristico servicio) throws IOException {
        // Solo se actualiza la lista si se pudo guardar el servicio.
        archivo.guardarServicio(servicio);
        servicios.add(servicio);
    }

    public String obtenerServicios() {
        return obtenerServicios("", "");
    }

    public String obtenerServicios(String nombre, String tipo) {
        StringBuilder lista = new StringBuilder();
        for (Registrable registro : servicios) {
            if (registro instanceof ServicioTuristico servicio) {
                boolean coincideNombre = servicio.getNombre().toLowerCase().contains(nombre.toLowerCase());
                boolean coincideTipo = tipo.isEmpty() || tipo.equals(servicio.getTipo());
                if (coincideNombre && coincideTipo) {
                    lista.append(registro.mostrarResumen()).append("\n\n");
                }
            }
        }
        return lista.isEmpty() ? "No se encontraron servicios." : lista.toString();
    }
}
