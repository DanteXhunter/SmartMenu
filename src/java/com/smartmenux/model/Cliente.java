package com.smartmenux.model;

/**
 * Clase que representa un cliente del sistema
 */
public class Cliente {

    private int id;
    private String nombre;
    private String telefono;
    private String correoCliente;

    // Constructor vacío
    public Cliente() {
    }

    // Constructor completo
    public Cliente(int id, String nombre, String telefono, String correoCliente) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correoCliente = correoCliente;
    }

    // Constructor sin ID (para crear nuevos)
    public Cliente(String nombre, String telefono, String correoCliente) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correoCliente = correoCliente;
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

    public String getCorreoCliente() {
        return correoCliente;
    }

    public void setCorreoCliente(String correoCliente) {
        this.correoCliente = correoCliente;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correoCliente='" + correoCliente + '\'' +
                '}';
    }
}
