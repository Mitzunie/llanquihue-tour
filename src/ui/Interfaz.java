package ui;

import data.GestorEntidades;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

import javax.swing.*;
import java.awt.*;

public class Interfaz extends JPanel {
    private final GestorEntidades gestor = new GestorEntidades();
    private final JTextArea lista = new JTextArea();

    public Interfaz() {
        setPreferredSize(new Dimension(639, 463));
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JButton ruta = new JButton("Ruta gastronómica");
        JButton paseo = new JButton("Paseo lacustre");
        JButton excursion = new JButton("Excursión cultural");

        JPanel botones = new JPanel(new GridLayout(1, 3, 8, 0));
        botones.setBorder(BorderFactory.createTitledBorder("Agregar servicio"));
        botones.add(ruta);
        botones.add(paseo);
        botones.add(excursion);
        add(botones, BorderLayout.NORTH);

        lista.setEditable(false);
        lista.setLineWrap(true);
        lista.setWrapStyleWord(true);
        lista.setText(gestor.obtenerServicios());
        lista.setCaretPosition(0);
        JScrollPane panelLista = new JScrollPane(lista);
        panelLista.setBorder(BorderFactory.createTitledBorder("Servicios registrados"));
        add(panelLista, BorderLayout.CENTER);

        ruta.addActionListener(e -> registrar("Ruta gastronómica", "Número de paradas"));
        paseo.addActionListener(e -> registrar("Paseo lacustre", "Tipo de embarcación"));
        excursion.addActionListener(e -> registrar("Excursión cultural", "Lugar histórico"));
    }

    // Los tres formularios comparten el nombre y la duración.
    private void registrar(String tipo, String campo) {
        JTextField nombre = new JTextField(18);
        JTextField horas = new JTextField();
        JTextField detalle = new JTextField();
        Object[] formulario = {"Nombre", nombre, "Duración en horas", horas, campo, detalle};
        String[] opciones = {"Guardar", "Cancelar"};

        while (JOptionPane.showOptionDialog(this, formulario, tipo,
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, opciones, opciones[0]) == 0) {
            String servicio = nombre.getText().trim();
            String dato = detalle.getText().trim();
            if (servicio.isEmpty() || dato.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos.");
                continue;
            }

            try {
                int duracion = Integer.parseInt(horas.getText().trim());
                if (duracion <= 0) {
                    JOptionPane.showMessageDialog(this, "La duración debe ser mayor que cero.");
                    continue;
                }

                switch (tipo) {
                    case "Ruta gastronómica" -> {
                        int paradas = Integer.parseInt(dato);
                        if (paradas <= 0) {
                            JOptionPane.showMessageDialog(this, "Ingresa al menos una parada.");
                            continue;
                        }
                        gestor.agregarEntidad(new RutaGastronomica(servicio, duracion, paradas));
                    }
                    case "Paseo lacustre" -> gestor.agregarEntidad(new PaseoLacustre(servicio, duracion, dato));
                    case "Excursión cultural" -> gestor.agregarEntidad(new ExcursionCultural(servicio, duracion, dato));
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Usa números enteros para las horas y las paradas.");
                continue;
            }

            lista.setText(gestor.obtenerServicios());
            lista.setCaretPosition(lista.getDocument().getLength());
            return;
        }
    }
}
