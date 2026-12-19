package data;

import model.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

public class ArchivoServicios {
    private static final Path ARCHIVO = Path.of("src/datos/servicios.txt");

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
        String tipo = datos[0].trim().toUpperCase();
        int horas = Integer.parseInt(datos[2].trim());
        ServicioTuristico servicio = ServicioTuristico.crear(tipo, datos[1], horas, datos[3].trim());
        if (datos.length == 6) {
            servicio.setGuia(datos[4], datos[5]);
        }
        return servicio;
    }

    public void guardarServicio(ServicioTuristico servicio) throws IOException {
        String base = servicio.getNombre() + ";" + servicio.getDuracionHoras() + ";";
        String linea;
        if (servicio instanceof RutaGastronomica ruta) {
            linea = "RUTA;" + base + ruta.getNumeroDeParadas();
        } else if (servicio instanceof PaseoLacustre paseo) {
            linea = "PASEO;" + base + paseo.getTipoEmbarcacion();
        } else if (servicio instanceof ExcursionCultural excursion) {
            linea = "EXCURSION;" + base + excursion.getLugarHistorico();
        } else {
            throw new DatoInvalidoException("Tipo desconocido.");
        }

        Guia guia = servicio.getGuia();
        if (guia != null) {
            linea += ";" + guia.getNombre() + ";" + guia.getTelefono();
        }

        String contenido = Files.readString(ARCHIVO);
        if (!contenido.isEmpty() && !contenido.endsWith("\n")) {
            linea = "\n" + linea;
        }
        Files.writeString(ARCHIVO, linea + "\n", StandardOpenOption.APPEND);
    }
}
