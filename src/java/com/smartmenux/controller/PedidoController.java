package com.smartmenux.controller;

import com.smartmenux.config.conexionMysql;
import com.smartmenux.model.Pedido;
import com.smartmenux.model.Pedido.DetallePlatillo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class PedidoController {
    
    /**
     * Obtener todos los pedidos (con total, sin cargar platillos)
     */
    public List<Pedido> obtenerTodos() {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT p.*, u.nombre AS nombre_usuario, " +
                     "COALESCE(SUM(pd.cantidad * pl.precio), 0) AS total " +
                     "FROM pedidos p " +
                     "INNER JOIN usuarios u ON p.id_usuario = u.id " +
                     "LEFT JOIN pedido_detalle pd ON p.id = pd.id_pedido " +
                     "LEFT JOIN platillos pl ON pd.id_platillo = pl.id " +
                     "GROUP BY p.id, p.mesa, p.id_usuario, p.estado, p.fecha, u.nombre " +
                     "ORDER BY p.fecha DESC";
        
        try (Connection conn = conexionMysql.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Pedido pedido = new Pedido(
                    rs.getInt("id"),
                    rs.getInt("mesa"),
                    rs.getInt("id_usuario"),
                    rs.getString("estado"),
                    rs.getTimestamp("fecha")
                );
                pedido.setNombreUsuario(rs.getString("nombre_usuario"));
                pedido.setTotal(rs.getDouble("total"));
                // NO establecemos platillos, se queda null
                
                pedidos.add(pedido);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener pedidos: " + e.getMessage());
            e.printStackTrace();
        }
        
        return pedidos;
    }
    
    /**
     * Obtener un pedido completo por ID (con detalles de platillos)
     */
    public Pedido obtenerPorId(int id) {
        String sql = "SELECT p.*, u.nombre AS nombre_usuario " +
                     "FROM pedidos p " +
                     "INNER JOIN usuarios u ON p.id_usuario = u.id " +
                     "WHERE p.id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Pedido pedido = new Pedido(
                    rs.getInt("id"),
                    rs.getInt("mesa"),
                    rs.getInt("id_usuario"),
                    rs.getString("estado"),
                    rs.getTimestamp("fecha")
                );
                pedido.setNombreUsuario(rs.getString("nombre_usuario"));
                
                // Cargar los platillos del pedido
                pedido.setPlatillos(obtenerPlatillosPorPedido(id));
                
                // Calcular el total
                pedido.setTotal(calcularTotal(pedido.getPlatillos()));
                
                return pedido;
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener pedido: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Obtener platillos de un pedido
     */
    private List<DetallePlatillo> obtenerPlatillosPorPedido(int idPedido) {
        List<DetallePlatillo> platillos = new ArrayList<>();
        String sql = "SELECT pd.id_platillo, pd.cantidad, pl.nombre, pl.precio " +
                     "FROM pedido_detalle pd " +
                     "INNER JOIN platillos pl ON pd.id_platillo = pl.id " +
                     "WHERE pd.id_pedido = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idPedido);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                DetallePlatillo detalle = new DetallePlatillo(
                    rs.getInt("id_platillo"),
                    rs.getString("nombre"),
                    rs.getInt("cantidad"),
                    rs.getDouble("precio")
                );
                platillos.add(detalle);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener platillos del pedido: " + e.getMessage());
            e.printStackTrace();
        }
        
        return platillos;
    }
    
    /**
     * Calcular total del pedido
     */
    private double calcularTotal(List<DetallePlatillo> platillos) {
        double total = 0;
        if (platillos != null) {
            for (DetallePlatillo detalle : platillos) {
                total += detalle.getPrecio() * detalle.getCantidad();
            }
        }
        return total;
    }
    
    /**
     * Crear un nuevo pedido con sus platillos
     */
    public boolean crear(Pedido pedido) {
        Connection conn = null;
        try {
            conn = conexionMysql.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción
            
            // 1. Insertar el pedido
            String sqlPedido = "INSERT INTO pedidos (mesa, id_usuario, estado) VALUES (?, ?, ?)";
            PreparedStatement pstmtPedido = conn.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS);
            pstmtPedido.setInt(1, pedido.getMesa());
            pstmtPedido.setInt(2, pedido.getIdUsuario());
            pstmtPedido.setString(3, pedido.getEstado() != null ? pedido.getEstado() : "pendiente");
            
            int filasAfectadas = pstmtPedido.executeUpdate();
            if (filasAfectadas == 0) {
                conn.rollback();
                return false;
            }
            
            // Obtener el ID generado
            ResultSet rs = pstmtPedido.getGeneratedKeys();
            int idPedido = 0;
            if (rs.next()) {
                idPedido = rs.getInt(1);
                pedido.setId(idPedido);
            }
            
            // 2. Insertar los platillos del pedido
            if (pedido.getPlatillos() != null && !pedido.getPlatillos().isEmpty()) {
                String sqlDetalle = "INSERT INTO pedido_detalle (id_pedido, id_platillo, cantidad) VALUES (?, ?, ?)";
                PreparedStatement pstmtDetalle = conn.prepareStatement(sqlDetalle);
                
                for (DetallePlatillo detalle : pedido.getPlatillos()) {
                    pstmtDetalle.setInt(1, idPedido);
                    pstmtDetalle.setInt(2, detalle.getIdPlatillo());
                    pstmtDetalle.setInt(3, detalle.getCantidad());
                    pstmtDetalle.addBatch();
                }
                
                pstmtDetalle.executeBatch();
            }
            
            conn.commit(); // Confirmar transacción
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error al crear pedido: " + e.getMessage());
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return false;
    }
    
    /**
     * Actualizar estado de un pedido
     */
    public boolean actualizarEstado(int id, String nuevoEstado) {
        String sql = "UPDATE pedidos SET estado = ? WHERE id = ?";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nuevoEstado);
            pstmt.setInt(2, id);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar estado: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Eliminar un pedido
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        try {
            conn = conexionMysql.getConnection();
            conn.setAutoCommit(false);
            
            // Eliminar detalles
            String sqlDetalles = "DELETE FROM pedido_detalle WHERE id_pedido = ?";
            PreparedStatement pstmtDetalles = conn.prepareStatement(sqlDetalles);
            pstmtDetalles.setInt(1, id);
            pstmtDetalles.executeUpdate();
            
            // Eliminar pedido
            String sqlPedido = "DELETE FROM pedidos WHERE id = ?";
            PreparedStatement pstmtPedido = conn.prepareStatement(sqlPedido);
            pstmtPedido.setInt(1, id);
            int filasAfectadas = pstmtPedido.executeUpdate();
            
            conn.commit();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar pedido: " + e.getMessage());
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return false;
    }
    
    /**
     * Obtener pedidos por estado
     */
    public List<Pedido> obtenerPorEstado(String estado) {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT p.*, u.nombre AS nombre_usuario " +
                     "FROM pedidos p " +
                     "INNER JOIN usuarios u ON p.id_usuario = u.id " +
                     "WHERE p.estado = ? " +
                     "ORDER BY p.fecha DESC";
        
        try (Connection conn = conexionMysql.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, estado);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Pedido pedido = new Pedido(
                    rs.getInt("id"),
                    rs.getInt("mesa"),
                    rs.getInt("id_usuario"),
                    rs.getString("estado"),
                    rs.getTimestamp("fecha")
                );
                pedido.setNombreUsuario(rs.getString("nombre_usuario"));
                pedidos.add(pedido);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener pedidos por estado: " + e.getMessage());
            e.printStackTrace();
        }
        
        return pedidos;
    }
}