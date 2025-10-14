package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginVista extends JFrame {
    // Componentes de la vista
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;
    private JButton btnCancelar;

    public LoginVista() {
        setTitle("VetCare - Inicio de Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        // Título
        JLabel lblTitulo = new JLabel("Inicio de Sesión", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        // Panel central (formulario)
        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new GridLayout(2, 2, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        panelCentro.setBackground(new Color(240, 248, 255));

        panelCentro.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panelCentro.add(txtUsuario);

        panelCentro.add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        panelCentro.add(txtContrasena);

        panel.add(panelCentro, BorderLayout.CENTER);

        // Panel inferior (botones)
        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(new Color(240, 248, 255));
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(100, 149, 237));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(220, 20, 60));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        panelInferior.add(btnIngresar);
        panelInferior.add(btnCancelar);
        panel.add(panelInferior, BorderLayout.SOUTH);

        add(panel);
    }

    // Métodos públicos para acceder a los componentes desde el controlador
    public String getUsuario() {
        return txtUsuario.getText();
    }

    public String getContrasena() {
        return new String(txtContrasena.getPassword());
    }

    public void limpiarCampos() {
        txtUsuario.setText("");
        txtContrasena.setText("");
    }

    // Permitir agregar controladores externos (MVC)
    public void addLoginListener(ActionListener listener) {
        btnIngresar.addActionListener(listener);
    }

    public void addCancelarListener(ActionListener listener) {
        btnCancelar.addActionListener(listener);
    }

    // Mostrar mensajes
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    // Método principal para pruebas
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginVista().setVisible(true);
        });
    }
}
