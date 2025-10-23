package com.codeup.models;

public class Estudiante {
    private int id;
    private String nombre;
    private int edad;
    private double nota1;
    private double nota2;
    private double nota3;

    public Estudiante(int id, String nombre, int edad, double nota1, double nota2, double nota3) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getNota1() { return nota1; }
    public double getNota2() { return nota2; }
    public double getNota3() { return nota3; }

    public void setId(int id) { this.id = id; }
}
