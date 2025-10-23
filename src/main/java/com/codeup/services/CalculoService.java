package com.codeup.services;

import com.codeup.models.Estudiante;

public class CalculoService {

    public double calcularPromedio(Estudiante e) {
        return (e.getNota1() + e.getNota2() + e.getNota3()) / 3;
    }

    public double calcularMaxima(Estudiante e) {
        return Math.max(e.getNota1(), Math.max(e.getNota2(), e.getNota3()));
    }

    public boolean estaAprobado(Estudiante e) {
        return calcularPromedio(e) >= 3.0;
    }
}

