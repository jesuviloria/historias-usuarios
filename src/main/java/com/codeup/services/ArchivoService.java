package com.codeup.services;

import com.codeup.models.Estudiante;

import java.io.*;
import java.util.*;

public class ArchivoService {

    public void guardarCSV(List<Estudiante> estudiantes, File archivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            bw.write("id,nombre,edad,nota1,nota2,nota3");
            bw.newLine();

            for (Estudiante e : estudiantes) {
                bw.write(e.getId() + "," + e.getNombre() + "," + e.getEdad() + ","
                        + e.getNota1() + "," + e.getNota2() + "," + e.getNota3());
                bw.newLine();
            }
        }
    }

    public List<Estudiante> cargarCSV(File archivo) throws IOException {
        var estudiantes = new ArrayList<Estudiante>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine(); // Saltar encabezado

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length != 6) throw new IOException("Formato CSV inválido");
                Estudiante e = new Estudiante(
                        Integer.parseInt(datos[0]),
                        datos[1],
                        Integer.parseInt(datos[2]),
                        Double.parseDouble(datos[3]),
                        Double.parseDouble(datos[4]),
                        Double.parseDouble(datos[5])
                );
                estudiantes.add(e);
            }
        }
        return estudiantes;
    }
}