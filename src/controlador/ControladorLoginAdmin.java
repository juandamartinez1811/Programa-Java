package controlador;

import vista.LoginVista;
import modelo.Administrador;
import modelo.ConexionBD;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 * ControladorLoginAdmin
 * ---------------------
 * Controlador encargado del inicio de sesión exclusivo para administradores
 * del sistema VetCare. Gestiona los eventos de la vista LoginVista y
 * valida las credenciales en la base de datos.
 */
public class ControladorLoginAdmin {

    private final LoginVista vista;

    // Constructor
    public ControladorLoginAdmin(LoginVista vista) {
        this.vista = vista;
        this.vista.addLoginListener(new LoginListener());
        this.vista.addCancelarListener(e -> vista.limpiarCampos());
    }

    /**
     * Clase interna que maneja el evento del botón "Ingresar"
     */
    private class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String usuario = vista.getUsuario().trim();
            String contrasena = vista.getContrasena().trim();

            if (usuario.isEmpty() || contrasena.isEmpty()) {
                vista.mostrarMensaje("⚠️ Por favor ingrese usuario y contraseña.");
                return;
            }

            Administrador admin = obtenerAdministrador(usuario, contrasena);

            if (admin != null) {
                JOptionPane.showMessageDialog(null,
                        "👑 Bienvenido " + admin.MostrarNombre() + " al panel de administración VetCare.",
                        "Acceso concedido",
                        JOptionPane.INFORMATION_MESSAGE);

                vista.dispose(); // Cierra la ventana del login
                // 🔹 Aquí puedes abrir la vista del menú principal del administrador
            } else {
                vista.mostrarMensaje("❌ Credenciales inválidas. Intente nuevamente.");
                vista.limpiarCampos();
            }
        }
    }

    /**
     * Obtiene el objeto Administrador validando usuario y contraseña.
     *
     * @param usuario    usuario ingresado
     * @param contrasena contraseña ingresada
     * @return Administrador si las credenciales son correctas, null si no
     */
    private Administrador obtenerAdministrador(String usuario, String contrasena) {
        String sql = "SELECT * FROM administrador WHERE usuario = ? AND contrasena = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario);
            stmt.setString(2, contrasena);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Administrador(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            rs.getString("contrasena")
                    );
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al validar credenciales del administrador: " + ex.getMessage());
            vista.mostrarMensaje("⚠️ Error al conectar con la base de datos.");
        }

        return null;
    }
}
