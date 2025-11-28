package com.mathew.gestionestudiante.services;

import com.mathew.gestionestudiante.modelos.Estudiantes;
import com.mathew.gestionestudiante.modelos.Notas;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/*
 * Author: Mathew Lara
 * Fecha y version: 27/11/2025 version: 1.0
 * Descripcion: Clase que implementa la logica de negocio del Servicio Web SOAP.
 * Define como se guardan los estudiantes en memoria (Listas estaticas),
 * como se calculan los promedios ponderados y como se gestionan las busquedas.
 * Esta clase es la que se publica en el servidor de aplicaciones.
 */
@WebService(endpointInterface = "com.mathew.gestionestudiante.services.EstudianteService")
public class EstudianteServiceImplement implements EstudianteService {

    // Listas estaticas para simular una base de datos en memoria
    private static final List<Estudiantes> estudiantes = new ArrayList<>();
    private static final List<Notas> notasList = new ArrayList<>();

    // Generador de IDs atomico para asegurar que sean unicos
    private static final AtomicLong idGenerado = new AtomicLong();

    @WebMethod
    @Override
    public List<Estudiantes> listar() {
        // Retorna la lista completa de estudiantes registrados
        return estudiantes;
    }

    @WebMethod
    @Override
    public Estudiantes estudiante(Estudiantes estudiantes) {
        // Asigna un ID unico al estudiante nuevo
        estudiantes.setIdEstudiante(idGenerado.getAndIncrement());
        // Lo guarda en la lista en memoria
        EstudianteServiceImplement.estudiantes.add(estudiantes);
        return estudiantes;
    }

    @WebMethod
    @Override
    public Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen) {
        // Busca si el estudiante existe antes de asignarle notas
        Estudiantes estudiantes = EstudianteServiceImplement.estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);

        if (estudiantes == null) {
            return null; // Si no existe el estudiante, no calcula notas
        }

        // Calculo del promedio ponderado segun las reglas de negocio
        // (Parciales valen 22% cada uno, Examen vale 34%)
        double promedio = n1 * 0.22 + n2 * 0.22 + n3 * 0.22 + examen * 0.34;
        String estado;

        // Determinacion del estado academico basado en el promedio
        if (promedio >= 7.0) {
            estado = "APROBADO";
        } else if (promedio > 3.6 && promedio <= 6.99) {
            estado = "SUPLETORIO";
        } else {
            estado = "REPROBADO";
        }

        // Creacion y guardado del objeto Notas
        Notas notas = new Notas();
        notas.setIdEstudiante(idEstudiante);
        notas.setNota1(n1);
        notas.setNota2(n2);
        notas.setNota3(n3);
        notas.setExamen(examen);
        notas.setPromedio(promedio);
        notas.setEstado(estado);

        notasList.add(notas);
        return notas;
    }

    @WebMethod
    @Override
    public Estudiantes buscarPorId(Long id) {
        // Uso de Streams para filtrar la lista y encontrar el estudiante por ID
        return estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Notas obtenerNotas(Long idEstudiante) {
        // Busca las notas asociadas al ID del estudiante
        return notasList.stream()
                .filter(n -> n.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);
    }
}
