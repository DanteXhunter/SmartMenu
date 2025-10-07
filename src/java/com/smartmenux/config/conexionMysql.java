package com.smartmenux.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionMysql {
    
    // Configuración de la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/smartmenu";
    private static final String USER = "cristopher";  // Cambia esto según tu configuración
    private static final String PASSWORD = "root";  // Cambia esto según tu configuración
    
    // Variable para almacenar la conexión única (Singleton)
    private static Connection connection = null;
    
    // Constructor privado para evitar instanciación
    private conexionMysql() {}
    
    /**
     * Obtiene una conexión a la base de datos
     * @return Connection objeto de conexión
     */
    public static Connection getConnection() {
        try {
            // Si la conexión no existe o está cerrada, crear una nueva
            if (connection == null || connection.isClosed()) {
                // Cargar el driver de MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Establecer la conexión
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                
                System.out.println("✅ Conexión a la base de datos establecida correctamente");
            }
            return connection;
            
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error: Driver de MySQL no encontrado");
            e.printStackTrace();
            return null;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar a la base de datos");
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Cierra la conexión a la base de datos
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✅ Conexión cerrada correctamente");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al cerrar la conexión");
            e.printStackTrace();
        }
    }
    
    /**
     * Método para probar la conexión
     */
    public static void testConnection() {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("🎉 ¡Conexión exitosa a smartmenu!");
            closeConnection();
        } else {
            System.out.println("💔 No se pudo conectar a la base de datos");
        }
    }
    
    // Método main para probar la conexión
    public static void main(String[] args) {
        testConnection();
    }
}