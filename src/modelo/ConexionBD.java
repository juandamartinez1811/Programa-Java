package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase ConexionBD
 * -----------------
 * Gestiona la conexión a la base de datos MySQL para el sistema VetCare.
 * Centraliza las credenciales y la URL de conexión.
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/vetcare";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Por defecto en XAMPP

    /**
     * Retorna una conexión activa a la base de datos.
     *
     * @return objeto Connection
     * @throws SQLException si ocurre un error de conexión
     */
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
