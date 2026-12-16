package ui;

import data.GestorServicios;
import java.io.IOException;
import model.ServicioTuristico;
import model.DatoInvalidoException;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

import javax.swing.*;
import java.awt.*;

public class Interfaz extends JPanel {
    private final GestorServicios gestor = new GestorServicios();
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
        JScrollPane panelLista = new JScrollPane(lista);
        panelLista.setBorder(BorderFactory.createTitledBorder("Servicios registrados"));
        add(panelLista, BorderLayout.CENTER);

        JButton buscar = new JButton("Buscar");
        JButton filtrar = new JButton("Filtrar por tipo");
        JButton todos = new JButton("Ver todos");
        JButton recargar = new JButton("Recargar");
        JPanel acciones = new JPanel(new GridLayout(1, 4, 8, 0));
        acciones.add(buscar);
        acciones.add(filtrar);
        acciones.add(todos);
        acciones.add(recargar);
        add(acciones, BorderLayout.SOUTH);

        buscar.addActionListener(e -> buscar());
        filtrar.addActionListener(e -> filtrar());
        todos.addActionListener(e -> mostrar(gestor.obtenerServicios()));
        recargar.addActionListener(e -> recargar());
        recargar();

        ruta.addActionListener(e -> registrar("Ruta gastronómica", "Número de paradas"));
        paseo.addActionListener(e -> registrar("Paseo lacustre", "Tipo de embarcación"));
        excursion.addActionListener(e -> registrar("Excursión cultural", "Lugar histórico"));
    }

    private void mostrar(String texto) {
        lista.setText(texto);
        lista.setCaretPosition(0);
    }

    private void recargar() {
        try {
            gestor.recargarServicios();
            mostrar(gestor.obtenerServicios());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudo cargar el archivo. " + e.getMessage());
        }
    }

    private void buscar() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del servicio");
        if (nombre != null) {
            mostrar(gestor.obtenerServicios(nombre.trim(), ""));
        }
    }

    private void filtrar() {
        String[] tipos = {"Ruta gastronómica", "Paseo lacustre", "Excursión cultural"};
        int opcion = JOptionPane.showOptionDialog(this, "Elige un tipo de servicio", "Filtrar",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, tipos, tipos[0]);
        if (opcion >= 0) {
            mostrar(gestor.obtenerServicios("", tipos[opcion]));
        }
    }

    // Los tres formularios comparten el nombre y la duración.
    private void registrar(String tipo, String campo) {
        JTextField nombre = new JTextField(18);
        JTextField horas = new JTextField();
        JTextField detalle = new JTextField();
        JTextField guia = new JTextField();
        JTextField telefono = new JTextField();
        Object[] formulario = {"Nombre", nombre, "Duración en horas", horas, campo, detalle,
                "Nombre del guía (opcional)", guia, "Teléfono del guía", telefono};
        String[] opciones = {"Guardar", "Cancelar"};

        while (JOptionPane.showOptionDialog(this, formulario, tipo,
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, opciones, opciones[0]) == 0) {
            String servicio = nombre.getText().trim();
            String dato = detalle.getText().trim();
            try {
                int duracion = Integer.parseInt(horas.getText().trim());
                ServicioTuristico nuevo = switch (tipo) {
                    case "Ruta gastronómica" -> new RutaGastronomica(servicio, duracion, Integer.parseInt(dato));
                    case "Paseo lacustre" -> new PaseoLacustre(servicio, duracion, dato);
                    default -> new ExcursionCultural(servicio, duracion, dato);
                };
                if (!guia.getText().isBlank() || !telefono.getText().isBlank()) {
                    nuevo.setGuia(guia.getText(), telefono.getText());
                }
                gestor.agregarEntidad(nuevo);
                mostrar(gestor.obtenerServicios());
                lista.setCaretPosition(lista.getDocument().getLength());
                return;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Usa números enteros para las horas y las paradas.");
            } catch (DatoInvalidoException e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "No se pudo guardar en servicios.txt.");
                return;
            }
        }
    }
}
