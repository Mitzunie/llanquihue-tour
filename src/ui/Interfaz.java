package ui;

import data.GestorEntidades;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

import javax.swing.*;
import java.awt.*;

public class Interfaz extends JPanel {
    private final GestorEntidades gestor = new GestorEntidades();
    private final JComboBox<String> tipo = new JComboBox<>(new String[]{
            "Ruta gastronómica", "Paseo lacustre", "Excursión cultural"
    });
    private final JTextField nombre = new JTextField();
    private final JTextField horas = new JTextField();
    private final JLabel etiqueta = new JLabel("Número de paradas");
    private final JTextField detalle = new JTextField();
    private final JTextArea lista = new JTextArea(16, 55);
    private final JLabel mensaje = new JLabel(" ");

    public Interfaz() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel formulario = new JPanel(new GridLayout(4, 2, 8, 6));
        formulario.add(new JLabel("Tipo de servicio"));
        formulario.add(tipo);
        formulario.add(new JLabel("Nombre"));
        formulario.add(nombre);
        formulario.add(new JLabel("Duración en horas"));
        formulario.add(horas);
        formulario.add(etiqueta);
        formulario.add(detalle);

        JButton agregar = new JButton("Agregar servicio");
        JPanel acciones = new JPanel(new BorderLayout());
        acciones.add(mensaje, BorderLayout.CENTER);
        acciones.add(agregar, BorderLayout.EAST);

        JPanel entrada = new JPanel(new BorderLayout(8, 8));
        entrada.add(formulario, BorderLayout.CENTER);
        entrada.add(acciones, BorderLayout.SOUTH);
        add(entrada, BorderLayout.NORTH);

        lista.setEditable(false);
        lista.setLineWrap(true);
        lista.setWrapStyleWord(true);
        lista.setText(gestor.obtenerServicios());
        lista.setCaretPosition(0);
        JScrollPane panelLista = new JScrollPane(lista);
        panelLista.setBorder(BorderFactory.createTitledBorder("Servicios registrados"));
        add(panelLista, BorderLayout.CENTER);

        tipo.addActionListener(e -> cambiarTipo());
        agregar.addActionListener(e -> agregarServicio());
    }

    private void cambiarTipo() {
        switch (tipo.getSelectedIndex()) {
            case 0 -> etiqueta.setText("Número de paradas");
            case 1 -> etiqueta.setText("Tipo de embarcación");
            case 2 -> etiqueta.setText("Lugar histórico");
        }
        detalle.setText("");
        mensaje.setText(" ");
    }

    private void agregarServicio() {
        String nombreServicio = nombre.getText().trim();
        String dato = detalle.getText().trim();
        if (nombreServicio.isEmpty() || dato.isEmpty()) {
            mensaje.setText("Completa el nombre y el campo de detalle.");
            return;
        }

        try {
            int duracion = Integer.parseInt(horas.getText().trim());
            if (duracion <= 0) {
                mensaje.setText("La duración debe ser mayor que cero.");
                return;
            }

            switch (tipo.getSelectedIndex()) {
                case 0 -> {
                    int paradas = Integer.parseInt(dato);
                    if (paradas <= 0) {
                        mensaje.setText("Ingresa al menos una parada.");
                        return;
                    }
                    gestor.agregarEntidad(new RutaGastronomica(nombreServicio, duracion, paradas));
                }
                case 1 -> gestor.agregarEntidad(new PaseoLacustre(nombreServicio, duracion, dato));
                case 2 -> gestor.agregarEntidad(new ExcursionCultural(nombreServicio, duracion, dato));
            }
        } catch (NumberFormatException e) {
            mensaje.setText("Usa números enteros para las horas y las paradas.");
            return;
        }

        lista.setText(gestor.obtenerServicios());
        lista.setCaretPosition(lista.getDocument().getLength());
        nombre.setText("");
        horas.setText("");
        detalle.setText("");
        mensaje.setText("Servicio agregado.");
        nombre.requestFocusInWindow();
    }
}
