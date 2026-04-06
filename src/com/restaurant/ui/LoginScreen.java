package com.restaurant.ui;

import com.restaurant.dao.UserDAO;
import com.restaurant.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginScreen extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;

    public LoginScreen() {
        setTitle("Swadish Saffron - Login / Signup");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        backBtn.setForeground(Color.WHITE);
        backBtn.setBackground(new Color(41, 128, 185));
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> {
            dispose();
            new SplashScreen().setVisible(true);
        });

        JLabel titleLabel = new JLabel("Welcome to Swadish Saffron");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        
        headerPanel.add(backBtn, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        formPanel.setBorder(new EmptyBorder(25, 40, 25, 40));

        JPanel userPanel = new JPanel(new GridLayout(2, 1));
        userPanel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        userPanel.add(usernameField);
        
        JPanel passPanel = new JPanel(new GridLayout(2, 1));
        passPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passPanel.add(passwordField);

        JPanel rolePanel = new JPanel(new GridLayout(2, 1));
        rolePanel.add(new JLabel("Role (Choose for Signup):"));
        roleCombo = new JComboBox<>(new String[]{"customer", "admin"});
        roleCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        rolePanel.add(roleCombo);

        formPanel.add(userPanel);
        formPanel.add(passPanel);
        formPanel.add(rolePanel);

        // Buttons Panel
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(39, 174, 96));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setOpaque(true);
        loginBtn.setBorderPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.addActionListener(e -> loginAction());

        JButton signupBtn = new JButton("Signup");
        signupBtn.setBackground(new Color(230, 126, 34));
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setFocusPainted(false);
        signupBtn.setOpaque(true);
        signupBtn.setBorderPainted(false);
        signupBtn.setFont(new Font("Arial", Font.BOLD, 14));
        signupBtn.addActionListener(e -> signupAction());

        btnPanel.add(loginBtn);
        btnPanel.add(signupBtn);
        formPanel.add(btnPanel);

        add(formPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void loginAction() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if(username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Username and Password!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserDAO dao = new UserDAO();
        User user = dao.getUserByUsernameAndPassword(username, password);
        
        if (user != null) {
            com.restaurant.utils.UserSession.getInstance().setCurrentUser(user);
            JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + user.getUsername() + " (" + user.getRole() + ")");
            dispose(); // close login screen
            // Route to correct dashboard
            if ("admin".equalsIgnoreCase(user.getRole())) {
                new com.restaurant.admin.AdminDashboard().setVisible(true);
            } else {
                new CustomerDashboardScreen().setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Account not found or invalid credentials!\nIf you are new, please click Signup.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void signupAction() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();
        
        if(username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cannot signup with empty fields!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserDAO dao = new UserDAO();
        // Check if user already exists
        if(dao.getUserByUsernameAndPassword(username, password) != null) {
             JOptionPane.showMessageDialog(this, "You already have an account! Please click Login.", "Already Exists", JOptionPane.INFORMATION_MESSAGE);
             return;
        }

        if (dao.addUser(new User(0, username, password, role))) {
            JOptionPane.showMessageDialog(this, "Signup Successful as " + role + "!\nYou can now login.", "Success", JOptionPane.INFORMATION_MESSAGE);
            // Optionally auto-clear fields here
            passwordField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Error during signup! Username might already be taken.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Set basic modern Look & Feel if available
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        new LoginScreen();
    }
}
