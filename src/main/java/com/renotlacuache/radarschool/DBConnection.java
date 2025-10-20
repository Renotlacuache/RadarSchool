package com.renotlacuache.radarschool;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Axel
 */
public class DBConnection {

    public static final String URL = "jdbc:mysql://localhost:3306/radarschool";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Cargar el driver.
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer la conexión.
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos.");

        } catch (ClassNotFoundException e) {
            System.err.println("No se encontró el driver JDBC: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
        }

        return connection;
    }

    // Método para cerrar la conexión de forma segura.
    public static void close(Connection connection) {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
    
    // Función para probar la conexión a base de datos.
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        DBConnection.close(conn);
    }
}
