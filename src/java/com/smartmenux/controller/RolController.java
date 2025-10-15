package com.smartmenux.controller;

import com.smartmenux.config.conexionMysql;
import com.smartmenux.model.Rol;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador para operaciones CRUD de Roles
 */


public class RolController {
    
    
    
    /**
     * Obtener todos los roles
     */
    public List<Rol> obtenerTodos() {
        List<Rol> roles = new ArrayList<>();
        String sql = "SELECT * FROM roles";
        
        try (Connection conn = conexionMysql.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Rol rol = new Rol(
                    rs.getInt("id"),
                    rs.getString("nombre")
                );
                roles.add(rol);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener roles: " + e.getMessage());
            e.printStackTrace();
        }
        
        return roles;
    }
    
    
    
    /**
     * Obtener un rol por ID
     */
    public Rol obtenerPorId(int id) {
        String sql = "SELECT * FROM roles WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Rol(
                    rs.getInt("id"),
                    rs.getString("nombre")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener rol: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    
    
    /**
     * Crear un nuevo rol
     */
    public boolean crear(Rol rol) {
        String sql = "INSERT INTO roles (nombre) VALUES (?)";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, rol.getNombre());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    rol.setId(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error al crear rol: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    
    
    /**
     * Actualizar un rol
     */
    public boolean actualizar(Rol rol) {
        String sql = "UPDATE roles SET nombre = ? WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, rol.getNombre());
            pstmt.setInt(2, rol.getId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar rol: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    
    
    /**
     * Eliminar un rol
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM roles WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar rol: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
}