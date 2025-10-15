package com.smartmenux.model;

/**
 * Clase que representa un usuario del sistema
 */
public class User {
    
    private int id;
    private String nombre;
    private String correo;
    private String contraseña;
    private int idRol;
    
    // Atributo extra para mostrar el nombre del rol (no está en la BD)
    private String nombreRol;
    
    // Constructor vacío
    public User() {
    }
    
    // Constructor completo
    public User(int id, String nombre, String correo, String contraseña, int idRol) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.idRol = idRol;
    }
    
    // Constructor sin ID (para crear nuevos)
    public User(String nombre, String correo, String contraseña, int idRol) {
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.idRol = idRol;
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
    
    public String getCorreo() {
        return correo;
    }
    
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public String getContraseña() {
        return contraseña;
    }
    
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    public int getIdRol() {
        return idRol;
    }
    
    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }
    
    public String getNombreRol() {
        return nombreRol;
    }
    
    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", idRol=" + idRol +
                ", nombreRol='" + nombreRol + '\'' +
                '}';
    }
}