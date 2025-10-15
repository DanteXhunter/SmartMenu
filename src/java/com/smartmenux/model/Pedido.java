package com.smartmenux.model;

import java.util.Date;
import java.util.List;

/**
 * Clase que representa un pedido (simplificado)
 */
public class Pedido {
    
    private int id;
    private int mesa;
    private int idUsuario;
    private String estado; // pendiente, en preparación, listo, entregado
    private Date fecha;
    
    // Atributos extras (no están en la BD)
    private String nombreUsuario; // Nombre del mesero
    private List<DetallePlatillo> platillos; // Lista de platillos del pedido
    private double total; // Total calculado
    
    // Constructor vacío
    public Pedido() {
    }
    
    // Constructor completo
    public Pedido(int id, int mesa, int idUsuario, String estado, Date fecha) {
        this.id = id;
        this.mesa = mesa;
        this.idUsuario = idUsuario;
        this.estado = estado;
        this.fecha = fecha;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getMesa() {
        return mesa;
    }
    
    public void setMesa(int mesa) {
        this.mesa = mesa;
    }
    
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    
    public List<DetallePlatillo> getPlatillos() {
        return platillos;
    }
    
    public void setPlatillos(List<DetallePlatillo> platillos) {
        this.platillos = platillos;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    /**
     * Clase interna para representar los platillos del pedido
     */
    public static class DetallePlatillo {
        private int idPlatillo;
        private String nombrePlatillo;
        private int cantidad;
        private double precio;
        
        public DetallePlatillo() {
        }
        
        public DetallePlatillo(int idPlatillo, String nombrePlatillo, int cantidad, double precio) {
            this.idPlatillo = idPlatillo;
            this.nombrePlatillo = nombrePlatillo;
            this.cantidad = cantidad;
            this.precio = precio;
        }
        
        // Getters y Setters
        public int getIdPlatillo() {
            return idPlatillo;
        }
        
        public void setIdPlatillo(int idPlatillo) {
            this.idPlatillo = idPlatillo;
        }
        
        public String getNombrePlatillo() {
            return nombrePlatillo;
        }
        
        public void setNombrePlatillo(String nombrePlatillo) {
            this.nombrePlatillo = nombrePlatillo;
        }
        
        public int getCantidad() {
            return cantidad;
        }
        
        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }
        
        public double getPrecio() {
            return precio;
        }
        
        public void setPrecio(double precio) {
            this.precio = precio;
        }
        
        @Override
        public String toString() {
            return "DetallePlatillo{" +
                    "idPlatillo=" + idPlatillo +
                    ", nombrePlatillo='" + nombrePlatillo + '\'' +
                    ", cantidad=" + cantidad +
                    ", precio=" + precio +
                    '}';
        }
    }
    
    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", mesa=" + mesa +
                ", idUsuario=" + idUsuario +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", estado='" + estado + '\'' +
                ", fecha=" + fecha +
                ", total=" + total +
                ", platillos=" + platillos +
                '}';
    }
}