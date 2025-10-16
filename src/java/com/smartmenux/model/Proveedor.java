package com.smartmenux.model;

/**
 * Clase que representa un proveedor
 */
public class Proveedor {
    
    private int id;
    private String nombre;
    private String telefono;
    private String correoProveedor;
    
    // Constructor vacío
    public Proveedor() {
    }
    
    // Constructor completo
    public Proveedor(int id, String nombre, String telefono, String correoProveedor) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correoProveedor = correoProveedor;
    }
    
    // Constructor sin ID (para crear nuevos)
    public Proveedor(String nombre, String telefono, String correoProveedor) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correoProveedor = correoProveedor;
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
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getCorreoProveedor() {
        return correoProveedor;
    }
    
    public void setCorreoProveedor(String correoProveedor) {
        this.correoProveedor = correoProveedor;
    }
    
    @Override
    public String toString() {
        return "Proveedor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correoProveedor='" + correoProveedor + '\'' +
                '}';
    }
}