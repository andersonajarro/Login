package com.mycompany.login;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private int attempts = 0;
    private final int MAX_ATTEMPTS = 3;

    public Login() {
        setTitle("Login System"); 
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel(" Username:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel(" Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnIngresar = new JButton("Login");
        add(btnIngresar);

        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processLogin();
            }
        });
    }

    private void processLogin() {
        String user = txtUsuario.getText();
        String pass = new String(txtPassword.getPassword());

        if (user.equals("Estudiante") && pass.equals("12345678")) {
            JOptionPane.showMessageDialog(this, "Access granted. Loading Menu...");
            openMainMenu();
        } else {
            attempts++;
            if (attempts >= MAX_ATTEMPTS) {
                JOptionPane.showMessageDialog(this, "USER BLOCKED", "Critical Error", JOptionPane.ERROR_MESSAGE);
                txtUsuario.setEnabled(false);
                txtPassword.setEnabled(false);
                btnIngresar.setEnabled(false);
            } else {
                int remaining = MAX_ATTEMPTS - attempts;
                JOptionPane.showMessageDialog(this, "Invalid credentials. \nRemaining attempts: " + remaining);
            }
        }
    }

    private void openMainMenu() {
        JFrame mainMenu = new JFrame("Main Menu");
        mainMenu.setSize(400, 300);
        mainMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainMenu.setLocationRelativeTo(null);
        mainMenu.setLayout(new FlowLayout());

        JLabel welcomeMsg = new JLabel("Welcome! Modules: User Maintenance | Password Reset");
        mainMenu.add(welcomeMsg);
        
        mainMenu.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}