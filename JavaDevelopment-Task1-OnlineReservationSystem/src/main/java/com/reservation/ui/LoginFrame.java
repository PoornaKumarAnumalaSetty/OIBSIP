package com.reservation.ui;

import com.reservation.dao.UserDAO;
import com.reservation.ui.MainMenuFrame;
import com.reservation.util.ValidationUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Login window for the Online Train Reservation System.
 */
public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private final UserDAO userDAO = new UserDAO();

    public LoginFrame() {
        setTitle("Online Train Reservation - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setMinimumSize(new Dimension(400, 300));
        setLocationRelativeTo(null); // center

        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Header
        JLabel header = new JLabel("ONLINE TRAIN RESERVATION", SwingConstants.CENTER);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 18f));
        JLabel sub = new JLabel("SYSTEM", SwingConstants.CENTER);
        sub.setFont(sub.getFont().deriveFont(Font.BOLD, 14f));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.add(header);
        headerPanel.add(sub);
        headerPanel.setBorder(new EmptyBorder(8, 8, 12, 8));

        root.add(headerPanel, BorderLayout.NORTH);

        // Center form
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username label
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(new JLabel("Username"), gbc);

        // Username field
        usernameField = new JTextField(20);
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(usernameField, gbc);

        // Password label
        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(new JLabel("Password"), gbc);

        // Password field
        passwordField = new JPasswordField(20);
        gbc.gridx = 0;
        gbc.gridy = 3;
        form.add(passwordField, gbc);

        root.add(form, BorderLayout.CENTER);

        // Buttons
        JButton loginBtn = new JButton("LOGIN");
        JButton clearBtn = new JButton("CLEAR");
        JButton exitBtn = new JButton("EXIT");

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        btnPanel.add(loginBtn);
        btnPanel.add(clearBtn);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(btnPanel, BorderLayout.CENTER);
        JPanel exitPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        exitPanel.add(exitBtn);
        bottomPanel.add(exitPanel, BorderLayout.SOUTH);

        root.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(root);

        // Enter key triggers login when password field focused
        getRootPane().setDefaultButton(loginBtn);

        // Actions
        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                usernameField.setText("");
                passwordField.setText("");
                usernameField.requestFocus();
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(LoginFrame.this,
                        "Are you sure you want to exit?",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }

    private void performLogin() {
        String username = usernameField.getText();
        char[] pwd = passwordField.getPassword();
        String password = pwd == null ? null : new String(pwd);

        if (!ValidationUtil.isNotEmpty(username) || !ValidationUtil.isNotEmpty(password)) {
            JOptionPane.showMessageDialog(this, "Please enter username and password.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean ok;
        try {
            ok = userDAO.validateLogin(username.trim(), password);
        } catch (Exception ex) {
            // Keep user-friendly; log technical details to stderr for debugging
            System.err.println("Login error: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, "An error occurred while attempting to login. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (ok) {
            JOptionPane.showMessageDialog(this, "Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            // Open main menu and pass username
            SwingUtilities.invokeLater(() -> {
                MainMenuFrame mainMenu = new MainMenuFrame(username.trim());
                mainMenu.setVisible(true);
            });
            // Close login frame
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Authentication Failed",
                    JOptionPane.WARNING_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }
}
