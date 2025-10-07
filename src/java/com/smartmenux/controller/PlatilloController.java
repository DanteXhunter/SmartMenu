package com.smartmenux.controller;

import com.smartmenux.config.conexionMysql;
import com.smartmenux.model.Platillo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador para operaciones CRUD de Platillos
 */
public class PlatilloController {
    
    /**
     * Obtener todos los platillos
     */
    public List<Platillo> obtenerTodos() {
        List<Platillo> platillos = new ArrayList<>();
        String sql = "SELECT * FROM platillos";
        
        try (Connection conn = conexionMysql.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Platillo platillo = new Platillo(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getDouble("precio"),
                    rs.getBoolean("disponible")
                );
                platillos.add(platillo);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener platillos: " + e.getMessage());
            e.printStackTrace();
        }
        
        return platillos;
    }
    
    /**
     * Obtener un platillo por ID
     */
    public Platillo obtenerPorId(int id) {
        String sql = "SELECT * FROM platillos WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Platillo(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getDouble("precio"),
                    rs.getBoolean("disponible")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener platillo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Crear un nuevo platillo
     */
    public boolean crear(Platillo platillo) {
        String sql = "INSERT INTO platillos (nombre, descripcion, precio, disponible) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, platillo.getNombre());
            pstmt.setString(2, platillo.getDescripcion());
            pstmt.setDouble(3, platillo.getPrecio());
            pstmt.setBoolean(4, platillo.isDisponible());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    platillo.setId(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error al crear platillo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Actualizar un platillo
     */
    public boolean actualizar(Platillo platillo) {
        String sql = "UPDATE platillos SET nombre = ?, descripcion = ?, precio = ?, disponible = ? WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, platillo.getNombre());
            pstmt.setString(2, platillo.getDescripcion());
            pstmt.setDouble(3, platillo.getPrecio());
            pstmt.setBoolean(4, platillo.isDisponible());
            pstmt.setInt(5, platillo.getId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar platillo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Eliminar un platillo
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM platillos WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar platillo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Obtener platillos disponibles
     */
    public List<Platillo> obtenerDisponibles() {
        List<Platillo> platillos = new ArrayList<>();
        String sql = "SELECT * FROM platillos WHERE disponible = TRUE";
        
        try (Connection conn = conexionMysql.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Platillo platillo = new Platillo(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getDouble("precio"),
                    rs.getBoolean("disponible")
                );
                platillos.add(platillo);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener platillos disponibles: " + e.getMessage());
            e.printStackTrace();
        }
        
        return platillos;
    }
}