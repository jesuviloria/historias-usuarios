package com.codeup.views;

import com.codeup.models.Estudiante;
import com.codeup.services.ArchivoService;
import com.codeup.services.CalculoService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RegistroEstudianteFrame extends JFrame {
    private final JTextField txtNombre = new JTextField(15);
    private final JSpinner spEdad = new JSpinner(new SpinnerNumberModel(18, 1, 100, 1));
    private final JTextField txtNota1 = new JTextField(5);
    private final JTextField txtNota2 = new JTextField(5);
    private final JTextField txtNota3 = new JTextField(5);
    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"ID","Nombre","Edad","Nota1","Nota2","Nota3"}, 0);
    private final JTable tabla = new JTable(modelo);
    private final List<Estudiante> lista = new ArrayList<>();
    private final CalculoService calc = new CalculoService();
    private final ArchivoService archivoService = new ArchivoService();

    public RegistroEstudianteFrame() {
        setTitle("Registro de Estudiantes");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        construirUI();
    }

    private void construirUI() {
        var pnl = new JPanel(new GridLayout(6, 2, 5, 5));
        pnl.add(new JLabel("Nombre:")); pnl.add(txtNombre);
        pnl.add(new JLabel("Edad:")); pnl.add(spEdad);
        pnl.add(new JLabel("Nota 1:")); pnl.add(txtNota1);
        pnl.add(new JLabel("Nota 2:")); pnl.add(txtNota2);
        pnl.add(new JLabel("Nota 3:")); pnl.add(txtNota3);

        var btnGuardar = new JButton("Guardar");
        var btnCSV = new JButton("Guardar CSV");
        var btnCargar = new JButton("Cargar CSV");
        var btnCalcular = new JButton("Calcular");

        pnl.add(btnGuardar);
        pnl.add(btnCalcular);
        pnl.add(btnCSV);
        pnl.add(btnCargar);

        var scroll = new JScrollPane(tabla);
        add(pnl, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> guardar());
        btnCSV.addActionListener(e -> guardarCSV());
        btnCargar.addActionListener(e -> cargarCSV());
        btnCalcular.addActionListener(e -> calcular());
    }

    private void guardar() {
        try {
            String nombre = txtNombre.getText().trim();
            int edad = (int) spEdad.getValue();
            double n1 = Double.parseDouble(txtNota1.getText());
            double n2 = Double.parseDouble(txtNota2.getText());
            double n3 = Double.parseDouble(txtNota3.getText());

            if (nombre.isBlank()) throw new IllegalArgumentException("Nombre obligatorio");
            if (n1 < 0 || n1 > 5 || n2 < 0 || n2 > 5 || n3 < 0 || n3 > 5)
                throw new IllegalArgumentException("Las notas deben estar entre 0 y 5.");

            int id = lista.size() + 1;
            var est = new Estudiante(id, nombre, edad, n1, n2, n3);
            lista.add(est);
            actualizarLista();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calcular() {
        if (lista.isEmpty()) return;
        var e = lista.getLast();
        double prom = calc.calcularPromedio(e);
        double max = calc.calcularMaxima(e);
        boolean aprobado = calc.estaAprobado(e);

        JOptionPane.showMessageDialog(this,
                "Promedio: " + prom + "\nMáxima: " + max + "\nEstado: " + (aprobado ? "Aprobado" : "Reprobado"));
    }

    private void guardarCSV() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                archivoService.guardarCSV(lista, chooser.getSelectedFile());
                JOptionPane.showMessageDialog(this, "Datos guardados correctamente.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarCSV() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                var nuevos = archivoService.cargarCSV(chooser.getSelectedFile());
                lista.clear();
                lista.addAll(nuevos);
                actualizarLista();
                JOptionPane.showMessageDialog(this, "Datos cargados correctamente.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al cargar archivo: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actualizarLista() {
        modelo.setRowCount(0);
        for (Estudiante e : lista) {
            modelo.addRow(new Object[]{e.getId(), e.getNombre(), e.getEdad(),
                    e.getNota1(), e.getNota2(), e.getNota3()});
        }
    }
}