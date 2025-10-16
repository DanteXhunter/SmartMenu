package com.smartmenux.model;

/**
 * Clase que representa un insumo del inventario
 */
public class Inventario {
    
    private int id;
    private String nombreInsumo;
    private int cantidad;
    private String unidad;
    
    // Constructor vacío
    public Inventario() {
    }
    
    // Constructor completo
    public Inventario(int id, String nombreInsumo, int cantidad, String unidad) {
        this.id = id;
        this.nombreInsumo = nombreInsumo;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }
    
    // Constructor sin ID (para crear nuevos)
    public Inventario(String nombreInsumo, int cantidad, String unidad) {
        this.nombreInsumo = nombreInsumo;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombreInsumo() {
        return nombreInsumo;
    }
    
    public void setNombreInsumo(String nombreInsumo) {
        this.nombreInsumo = nombreInsumo;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public String getUnidad() {
        return unidad;
    }
    
    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }
    
    @Override
    public String toString() {
        return "Inventario{" +
                "id=" + id +
                ", nombreInsumo='" + nombreInsumo + '\'' +
                ", cantidad=" + cantidad +
                ", unidad='" + unidad + '\'' +
                '}';
    }
}