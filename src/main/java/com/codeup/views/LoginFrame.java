package com.codeup.views;

import com.codeup.services.UsuarioService;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class LoginFrame extends JFrame {
    private final JTextField txtUsuario = new JTextField(15);
    private final JPasswordField txtPassword = new JPasswordField(15);
    private final JLabel lblMensaje = new JLabel();
    private final UsuarioService usuarioService = new UsuarioService();

    public LoginFrame() {
        setTitle("Login - Sistema Académico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 5, 5));

        add(new JLabel("Usuario:"));
        add(txtUsuario);
        add(new JLabel("Contraseña:"));
        add(txtPassword);
        add(lblMensaje);
        JButton btnIngresar = new JButton("Ingresar");
        add(btnIngresar);

        btnIngresar.addActionListener(e -> ingresar());
        pack();
    }

    private void ingresar() {
        String user = txtUsuario.getText().trim();
        char[] pass = txtPassword.getPassword();

        if (user.isBlank() || pass.length == 0) {
            lblMensaje.setText("Usuario y contraseña son obligatorios.");
            return;
        }

        boolean ok = usuarioService.autenticar(user, pass);
        Arrays.fill(pass, '\0'); // Limpiar

        if (ok) {
            var frame = new RegistroEstudianteFrame();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            dispose();
        } else {
            lblMensaje.setText("Credenciales inválidas.");
        }
    }
}
