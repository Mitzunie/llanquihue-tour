package data;

import model.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class LectorArchivo {
    static final Path ARCHIVO = Path.of("src/datos/servicios.txt");

    public ArrayList<Registrable> cargarServicios() throws IOException {
        ArrayList<Registrable> servicios = new ArrayList<>();
        int numero = 0;
        for (String linea : Files.readAllLines(ARCHIVO)) {
            numero++;
            if (!linea.isBlank()) {
                try {
                    servicios.add(convertir(linea));
                } catch (IllegalArgumentException e) {
                    throw new IOException("Revisa la línea " + numero + " de servicios.txt.", e);
                }
            }
        }
        return servicios;
    }

    private ServicioTuristico convertir(String linea) {
        String[] datos = linea.split(";", -1);
        // Los servicios antiguos tienen cuatro campos y los que incluyen guía tienen seis.
        if (datos.length != 4 && datos.length != 6) {
            throw new DatoInvalidoException("Registro incompleto.");
        }
        String nombre = datos[1];
        int horas = Integer.parseInt(datos[2].trim());
        String detalle = datos[3].trim();
        ServicioTuristico servicio = switch (datos[0].trim().toUpperCase()) {
            case "RUTA" -> new RutaGastronomica(nombre, horas, Integer.parseInt(detalle));
            case "PASEO" -> new PaseoLacustre(nombre, horas, detalle);
            case "EXCURSION" -> new ExcursionCultural(nombre, horas, detalle);
            default -> throw new DatoInvalidoException("Tipo desconocido.");
        };
        if (datos.length == 6) {
            servicio.setGuia(datos[4], datos[5]);
        }
        return servicio;
    }
}
