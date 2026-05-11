package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Variables de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/ncr_nexus";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    // Método para conectar
    public Connection conectar() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("Conexión exitosa a la base de datos.");

        } catch (SQLException e) {

            System.out.println("Error de conexión: " + e.getMessage());

        }

        return conexion;
    }
}