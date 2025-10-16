package com.smartmenux.controller;

import com.smartmenux.config.conexionMysql;
import com.smartmenux.model.Inventario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador para operaciones CRUD de Inventario
 */
public class InventarioController {
    
    /**
     * Obtener todos los insumos
     */
    public List<Inventario> obtenerTodos() {
        List<Inventario> insumos = new ArrayList<>();
        String sql = "SELECT * FROM inventario ORDER BY id ASC";
        
        try (Connection conn = conexionMysql.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Inventario insumo = new Inventario(
                    rs.getInt("id"),
                    rs.getString("nombre_insumo"),
                    rs.getInt("cantidad"),
                    rs.getString("unidad")
                );
                insumos.add(insumo);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener inventario: " + e.getMessage());
            e.printStackTrace();
        }
        
        return insumos;
    }
    
    /**
     * Obtener un insumo por ID
     */
    public Inventario obtenerPorId(int id) {
        String sql = "SELECT * FROM inventario WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Inventario(
                    rs.getInt("id"),
                    rs.getString("nombre_insumo"),
                    rs.getInt("cantidad"),
                    rs.getString("unidad")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener insumo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Crear un nuevo insumo
     */
    public boolean crear(Inventario insumo) {
        String sql = "INSERT INTO inventario (nombre_insumo, cantidad, unidad) VALUES (?, ?, ?)";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, insumo.getNombreInsumo());
            pstmt.setInt(2, insumo.getCantidad());
            pstmt.setString(3, insumo.getUnidad());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    insumo.setId(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error al crear insumo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Actualizar un insumo
     */
    public boolean actualizar(Inventario insumo) {
        String sql = "UPDATE inventario SET nombre_insumo = ?, cantidad = ?, unidad = ? WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, insumo.getNombreInsumo());
            pstmt.setInt(2, insumo.getCantidad());
            pstmt.setString(3, insumo.getUnidad());
            pstmt.setInt(4, insumo.getId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar insumo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Eliminar un insumo
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM inventario WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar insumo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Actualizar cantidad de un insumo (para sumar o restar)
     */
    public boolean actualizarCantidad(int id, int cantidadCambio) {
        String sql = "UPDATE inventario SET cantidad = cantidad + ? WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, cantidadCambio);
            pstmt.setInt(2, id);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar cantidad: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
}