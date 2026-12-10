
package com.tm352.rentalstaffclient;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import jakarta.xml.ws.WebServiceException;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Vehicle Rental System - Staff Login");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(243, 246, 250));
        mainPanel.setBorder(new EmptyBorder(25, 35, 25, 35));

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(new Color(25, 54, 82));
        header.setBorder(new EmptyBorder(18, 15, 18, 15));

        JLabel title = new JLabel(
                "VEHICLE RENTAL SYSTEM",
                SwingConstants.CENTER
        );

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel subtitle = new JLabel(
                "Rental Staff Portal",
                SwingConstants.CENTER
        );

        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        header.add(title);
        header.add(subtitle);

        // Login form
        JPanel form = new JPanel(new GridLayout(5, 1, 8, 8));
        form.setBackground(new Color(243, 246, 250));

        JLabel userLabel = new JLabel("Username");

        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel passwordLabel = new JLabel("Password");

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBackground(new Color(15, 145, 119));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setFocusPainted(false);

        form.add(userLabel);
        form.add(usernameField);
        form.add(passwordLabel);
        form.add(passwordField);
        form.add(loginButton);

        loginButton.addActionListener(e -> login());

        passwordField.addActionListener(e -> login());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(form, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private void login() {

        String username = usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            SoapConnection connection =
                    new SoapConnection(username, password);

            // Test authentication through a protected SOAP operation
            connection.getSoapPort().getAllVehicles();

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!\nWelcome to Vehicle Rental System.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            new DashboardFrame(connection).setVisible(true);
            dispose();

            // Staff dashboard will be opened in the next step.

        } catch (WebServiceException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login failed!\nInvalid credentials or server unavailable.",
                    "Authentication Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Connection error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
