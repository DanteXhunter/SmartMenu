package com.smartmenux.model;

/**
 * Clase que representa un rol de usuario
 */
public class Rol {
    
    private int id;
    private String nombre; // administrador, mesero, cocinero
    
    // Constructor vacío
    public Rol() {
    }
    
    // Constructor completo
    public Rol(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
    
    // Constructor sin ID (para crear nuevos)
    public Rol(String nombre) {
        this.nombre = nombre;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return "Rol{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}