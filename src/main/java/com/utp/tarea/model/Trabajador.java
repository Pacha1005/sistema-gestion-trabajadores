package com.utp.tarea.model;

import jakarta.persistence.*;

@Entity
@Table(name = "trabajadores")
public class Trabajador {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String nombre;
    
    @Column(nullable = false, unique = true, length = 8)
    private String dni;
    
    @Column(nullable = false, length = 50)
    private String rol;
    
    @Column(nullable = false, unique = true, length = 100)
    private String correo;
    
    @Column(columnDefinition = "TEXT")
    private String observacion;
    
    public Trabajador() {
    }
    
    public Trabajador(String nombre, String dni, String rol, String correo, String observacion) {
        this.nombre = nombre;
        this.dni = dni;
        this.rol = rol;
        this.correo = correo;
        this.observacion = observacion;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDni() {
        return dni;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
    
    public String getRol() {
        return rol;
    }
    
    public void setRol(String rol) {
        this.rol = rol;
    }
    
    public String getCorreo() {
        return correo;
    }
    
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public String getObservacion() {
        return observacion;
    }
    
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    @Override
    public String toString() {
        return "Trabajador{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", rol='" + rol + '\'' +
                ", correo='" + correo + '\'' +
                ", observacion='" + observacion + '\'' +
                '}';
    }
}