package com.mathew.gestionestudiante.modelos;

/*
 * Author: Mathew Lara
 * Fecha y version: 27/11/2025 version: 1.0
 * Descripcion: Clase modelo que representa las calificaciones de un estudiante.
 * Almacena las notas parciales, examen, promedio y el estado academico
 * (Aprobado, Reprobado, Supletorio). Esta vinculada a un estudiante mediante el ID.
 */
public class Notas {
    // ID del estudiante al que pertenecen estas notas
    private Long idEstudiante;
    // Atributos para las calificaciones parciales
    private double nota1;
    private double nota2;
    private double nota3;
    // Nota del examen final
    private double examen;
    // Promedio calculado
    private double promedio;
    // Estado final (Aprobado/Reprobado/Supletorio)
    private String estado;

    // Constructor vacio
    public Notas() {
    }

    // Constructor completo para inicializar todas las notas
    public Notas(Long idEstudiante, double nota1, double nota2, double nota3, double examen, double promedio, String estado) {
        this.idEstudiante = idEstudiante;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.examen = examen;
        this.promedio = promedio;
        this.estado = estado;
    }

    // Metodos de acceso (Getters y Setters)
    public Long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public double getExamen() {
        return examen;
    }

    public void setExamen(double examen) {
        this.examen = examen;
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}