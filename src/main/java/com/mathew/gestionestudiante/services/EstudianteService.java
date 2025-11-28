package com.mathew.gestionestudiante.services;

import com.mathew.gestionestudiante.modelos.Estudiantes;
import com.mathew.gestionestudiante.modelos.Notas;
import jakarta.jws.WebService;

import java.util.List;

/*
 * Author: Mathew Lara
 * Fecha y version: 27/11/2025 version: 1.0
 * Descripcion: Interfaz que define el contrato del Servicio Web (SEI - Service Endpoint Interface).
 * Aqui se declaran los metodos que estaran disponibles para ser consumidos
 * por el cliente SOAP, como listar, crear estudiante, calcular notas y buscar.
 * Se utiliza la anotacion @WebService de Jakarta EE.
 */
@WebService
public interface EstudianteService {
    // Metodo para obtener la lista completa de estudiantes
    List<Estudiantes> listar();

    // Metodo para registrar un nuevo estudiante
    Estudiantes estudiante(Estudiantes estudiantes);

    // Metodo para procesar las calificaciones y determinar el estado
    Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen);

    // Metodo para buscar un estudiante especifico por su ID
    Estudiantes buscarPorId(Long id);

    // Metodo para recuperar las notas asociadas a un estudiante
    Notas obtenerNotas(Long idEstudiante);
}