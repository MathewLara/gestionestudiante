package com.mathew.gestionestudiante.modelos;

/*
 * Author: Mathew Lara
 * Fecha y version: 27/11/2025 version: 1.0
 * Descripcion: Clase modelo que representa a la entidad Estudiante.
 * Contiene los atributos personales como nombre, apellido, correo, etc.
 * y metodos getters y setters.
 */
public class Estudiantes {
    // Atributos privados para la informacion del estudiante
    private Long idEstudiante;
    private String nombre;
    private String apellido;
    private String correo;
    private String direccion;
    private String telefono;
    // Relacion con la clase Notas (aunque en este ejercicio se maneja separado en el servicio)
    private Notas notas;

    // Constructor vacio requerido para la serializacion en servicios web
    public Estudiantes() {
    }

    // Constructor con parametros para inicializar un estudiante completo
    public Estudiantes(Long idEstudiante, String nombre, String apellido, String correo, String direccion, String telefono) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Metodos Getters y Setters para acceder y modificar los atributos privados
    public Long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Notas getNotas() {
        return notas;
    }
}