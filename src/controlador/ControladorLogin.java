package controlador;

import vista.LoginVista;
import modelo.Administrador;
import java.awt.event.*;
import java.sql.*;

public class ControladorLogin {
    private LoginVista vista;

    public ControladorLogin(LoginVista vista) {
        this.vista = vista;

        // Asignar los eventos de la vista
        this.vista.addLoginListener(new LoginListener());
        this.vista.addCancelarListener(e -> vista.limpiarCampos());
    }

    // Clase interna para manejar el evento del botón Ingresar
    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String usuario = vista.getUsuario();
            String contrasena = vista.getContrasena();

            if (usuario.isEmpty() || contrasena.isEmpty()) {
                vista.mostrarMensaje("Por favor complete todos los campos.");
                return;
            }

            // Validar credenciales
            if (validarCredenciales(usuario, contrasena)) {
                vista.mostrarMensaje("✅ Bienvenido " + usuario + " al sistema VetCare.");
                vista.dispose(); // Cierra la ventana del login
                // Aquí se puede abrir la siguiente ventana (por ejemplo, menú principal)
            } else {
                vista.mostrarMensaje("❌ Usuario o contraseña incorrectos.");
                vista.limpiarCampos();
            }
        }
    }

    // Método para validar credenciales con la base de datos
    private boolean validarCredenciales(String usuario, String contrasena) {
        boolean valido = false;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            // Conexión a la base de datos (igual que en conexion.php)
            String url = "jdbc:mysql://localhost:3306/vetcare";
            String user = "root";
            String password = ""; // contraseña por defecto de XAMPP
            conn = DriverManager.getConnection(url, user, password);

            // Consulta SQL
            String sql = "SELECT * FROM administrador WHERE usuario = ? AND contrasena = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario);
            stmt.setString(2, contrasena);

            rs = stmt.executeQuery();
            if (rs.next()) {
                valido = true;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            vista.mostrarMensaje("Error al conectar con la base de datos.");
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return valido;
    }
}
