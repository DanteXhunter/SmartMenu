package com.smartmenux.controller;

import com.smartmenux.config.conexionMysql;
import com.smartmenux.model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador para operaciones CRUD de Usuarios
 */
public class UserController {
    
    /**
     * Obtener todos los usuarios con nombre del rol
     */
    public List<User> obtenerTodos() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT u.*, r.nombre AS nombre_rol " +
                     "FROM usuarios u " +
                     "INNER JOIN roles r ON u.id_rol = r.id";
        
        try (Connection conn = conexionMysql.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("contraseña"),
                    rs.getInt("id_rol")
                );
                user.setNombreRol(rs.getString("nombre_rol"));
                users.add(user);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener usuarios: " + e.getMessage());
            e.printStackTrace();
        }
        
        return users;
    }   
    
    /**
     * Obtener un usuario por ID
     */
    public User obtenerPorId(int id) {
        String sql = "SELECT u.*, r.nombre AS nombre_rol " +
                     "FROM usuarios u " +
                     "INNER JOIN roles r ON u.id_rol = r.id " +
                     "WHERE u.id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("contraseña"),
                    rs.getInt("id_rol")
                );
                user.setNombreRol(rs.getString("nombre_rol"));
                return user;
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener usuario: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Obtener usuario por correo (para login)
     */
    public User obtenerPorCorreo(String correo) {
        String sql = "SELECT u.*, r.nombre AS nombre_rol " +
                     "FROM usuarios u " +
                     "INNER JOIN roles r ON u.id_rol = r.id " +
                     "WHERE u.correo = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, correo);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("contraseña"),
                    rs.getInt("id_rol")
                );
                user.setNombreRol(rs.getString("nombre_rol"));
                return user;
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener usuario por correo: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Crear un nuevo usuario
     */
    public boolean crear(User user) {
        String sql = "INSERT INTO usuarios (nombre, correo, contraseña, id_rol) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, user.getNombre());
            pstmt.setString(2, user.getCorreo());
            pstmt.setString(3, user.getContraseña());
            pstmt.setInt(4, user.getIdRol());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    user.setId(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error al crear usuario: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Actualizar un usuario
     */
    public boolean actualizar(User user) {
        String sql = "UPDATE usuarios SET nombre = ?, correo = ?, contraseña = ?, id_rol = ? WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getNombre());
            pstmt.setString(2, user.getCorreo());
            pstmt.setString(3, user.getContraseña());
            pstmt.setInt(4, user.getIdRol());
            pstmt.setInt(5, user.getId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Eliminar un usuario
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Obtener usuarios por rol
     */
    public List<User> obtenerPorRol(int idRol) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT u.*, r.nombre AS nombre_rol " +
                     "FROM usuarios u " +
                     "INNER JOIN roles r ON u.id_rol = r.id " +
                     "WHERE u.id_rol = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idRol);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("contraseña"),
                    rs.getInt("id_rol")
                );
                user.setNombreRol(rs.getString("nombre_rol"));
                users.add(user);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener usuarios por rol: " + e.getMessage());
            e.printStackTrace();
        }
        
        return users;
    }
}