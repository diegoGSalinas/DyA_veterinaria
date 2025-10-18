package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConexion {

    private static final String URL = "jdbc:mysql://localhost/veterinaria";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver JDBC de MySQL cargado correctamente.");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver JDBC de MySQL.");
            e.printStackTrace();
            throw new RuntimeException("Fallo al cargar el driver JDBC", e);
        }
    }

    public static Connection getConexion() throws SQLException {
        Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);

        return conexion;
    }
}
