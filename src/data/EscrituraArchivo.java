package data;

import model.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public class EscrituraArchivo {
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

        String contenido = Files.readString(LectorArchivo.ARCHIVO);
        if (!contenido.isEmpty() && !contenido.endsWith("\n")) {
            linea = "\n" + linea;
        }
        Files.writeString(LectorArchivo.ARCHIVO, linea + "\n", StandardOpenOption.APPEND);
    }
}
