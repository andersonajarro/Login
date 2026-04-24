package com.mycompany.login;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.JPanel;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.Component;
import java.util.ArrayList;

public class Login extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private int attempts = 0;
    private String lastUserTried = "";
    private ArrayList<Usuario> users = new ArrayList<>();

    public Login() {
        users.add(new Usuario("Garcia", "012345678", 1, true));
        users.add(new Usuario("Andres", "876543210", 0, true));
        users.add(new Usuario("Beatriz", "bea1410", 0, false));
        users.add(new Usuario("Carlos", "carlos8998", 0, true));
        users.add(new Usuario("Diana", "dian7878", 0, true));

        setTitle("System Access");
        setSize(350, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        txtUsuario = new JTextField();
        panel.add(txtUsuario);

        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        // BOTÓN RESTRINGIDO: Pide credenciales antes de mostrar nada
        JButton btnList = new JButton("Users");
        btnList.addActionListener(e -> restrictedStatusAccess());
        panel.add(btnList);

        JButton btnIngresar = new JButton("Login");
        btnIngresar.addActionListener(e -> processLogin());
        panel.add(btnIngresar);

        add(panel);
    }

    private void restrictedStatusAccess() {
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        Object[] message = {
                "Username:", userField,
                "Password:", passField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Validation Required", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            String u = userField.getText();
            String p = new String(passField.getPassword());
            boolean authorized = false;

            for (Usuario usr : users) {
                if (usr.getUsername().equals(u) && usr.getPassword().equals(p) && usr.getAccessLevel() == 1) {
                    authorized = true;
                    break;
                }
            }

            if (authorized) {
                showUserList();
            } else {
                JOptionPane.showMessageDialog(this, "ACCESS DENIED: Insufficient Privileges", "Security Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showUserList() {
        StringBuilder list = new StringBuilder("<html><b style='font-size:12px;'>User Directory:</b><br><br>");
        for (Usuario u : users) {
            String color = u.isActive() ? "green" : "red";
            list.append("<font color='").append(color).append("'> ● </font>")
                    .append(" ").append(u.getUsername()).append("<br>");
        }
        list.append("</html>");
        JOptionPane.showMessageDialog(this, list.toString(), "View", JOptionPane.PLAIN_MESSAGE);
    }

    private void processLogin() {
        String uTyped = txtUsuario.getText();
        String pTyped = new String(txtPassword.getPassword());

        if (!uTyped.equals(lastUserTried)) {
            attempts = 0;
            lastUserTried = uTyped;
        }

        Usuario found = null;
        for (Usuario u : users) {
            if (u.getUsername().equals(uTyped) && u.getPassword().equals(pTyped)) {
                found = u;
                break;
            }
        }

        if (found != null) {
            if (!found.isActive()) {
                JOptionPane.showMessageDialog(this, "Account suspended. Contact al administrador", "Security",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            attempts = 0;
            openMainMenu(found);
        } else {
            attempts++;
            if (attempts >= 3) {
                JOptionPane.showMessageDialog(this, "SYSTEM BLOCKED", "Security Alert", JOptionPane.ERROR_MESSAGE);
                System.exit(0);
            }
            JOptionPane.showMessageDialog(this, "Invalid credentials. Attempts" + attempts);
        }
    }

    private void openMainMenu(Usuario user) {
        JFrame mainMenu = new JFrame("Main Menu");
        mainMenu.setSize(400, 350);
        mainMenu.setLocationRelativeTo(null);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 10, 10, 10));

        JLabel welcome = new JLabel("Welcome, " + user.getUsername());
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        centerPanel.add(welcome);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        if (user.getAccessLevel() == 1) {
            JButton btnMaint = new JButton("User Management");
            btnMaint.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnMaint.addActionListener(e -> abrirMantenimiento());
            centerPanel.add(btnMaint);
            centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        JButton btnReset = new JButton("Reset Password");
        btnReset.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnReset.addActionListener(e -> abrirReinicioClave(user));
        centerPanel.add(btnReset);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton btnLogout = new JButton("Logout");
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.addActionListener(e -> {
            mainMenu.dispose();
            this.setVisible(true);
            txtUsuario.setText("");
            txtPassword.setText("");
        });
        centerPanel.add(btnLogout);

        mainMenu.add(centerPanel);
        mainMenu.setVisible(true);
        this.setVisible(false);
    }

    private void abrirMantenimiento() {
        JFrame frame = new JFrame("Panel");
        frame.setSize(550, 450);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);

        JPanel listPanel = new JPanel(new GridLayout(0, 3, 5, 5));
        listPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        for (Usuario u : users) {
            if (u.getAccessLevel() == 0) {
                JLabel lbl = new JLabel(" ● " + u.getUsername());
                lbl.setForeground(u.isActive() ? new Color(0, 150, 0) : Color.RED);
                listPanel.add(lbl);

                JButton btnToggle = new JButton(u.isActive() ? "Deactivate" : "Activate");
                btnToggle.addActionListener(e -> {
                    u.setActive(!u.isActive());
                    frame.dispose();
                    abrirMantenimiento();
                });
                listPanel.add(btnToggle);

                JButton btnEdit = new JButton("Edit");
                btnEdit.addActionListener(e -> {
                    JTextField editUser = new JTextField(u.getUsername());
                    JTextField editPass = new JTextField(u.getPassword());
                    Object[] editMessage = { "Username:", editUser, "Password:", editPass };

                    int res = JOptionPane.showConfirmDialog(frame, editMessage, "Edit User",
                            JOptionPane.OK_CANCEL_OPTION);
                    if (res == JOptionPane.OK_OPTION && !editUser.getText().isEmpty()) {
                        u.setUsername(editUser.getText());
                        u.setPassword(editPass.getText());
                        frame.dispose();
                        abrirMantenimiento();
                    }
                });
                listPanel.add(btnEdit);
            }
        }

        JPanel southPanel = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Add User");
        btnAdd.addActionListener(e -> {
            String n = JOptionPane.showInputDialog("Username:");
            String p = JOptionPane.showInputDialog("Password:");
            if (n != null && p != null && !n.isEmpty()) {
                users.add(new Usuario(n, p, 0, true));
                frame.dispose();
                abrirMantenimiento();
            }
        });

        JButton btnBack = new JButton("Go Back");
        btnBack.addActionListener(e -> frame.dispose());

        southPanel.add(btnAdd);
        southPanel.add(btnBack);
        frame.add(new JScrollPane(listPanel), BorderLayout.CENTER);
        frame.add(southPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private void abrirReinicioClave(Usuario user) {
        JFrame frame = new JFrame("Reset");
        frame.setSize(350, 250);
        frame.setLayout(new GridLayout(5, 1, 10, 10));
        frame.setLocationRelativeTo(null);

        JPasswordField p1 = new JPasswordField();
        JButton btnOk = new JButton("Update");
        JButton btnCancel = new JButton("Cancel");

        frame.add(new JLabel("  New Password:"));
        frame.add(p1);
        frame.add(btnOk);
        frame.add(btnCancel);

        btnCancel.addActionListener(e -> frame.dispose());
        btnOk.addActionListener(e -> {
            String pass = new String(p1.getPassword());
            if (pass.length() >= 13 && pass.matches(".*[A-Z].*") && pass.matches(".*[!@#$%^&*()].*")) {
                user.setPassword(pass);
                JOptionPane.showMessageDialog(frame, "Updated!");
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "Weak Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}