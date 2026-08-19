package com.onlineexam.ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import com.onlineexam.model.User;
import com.onlineexam.service.AuthenticationService;
import com.onlineexam.service.ExamService;

public class LoginFrame extends JFrame {
    private final AuthenticationService authenticationService;
    private final ExamService examService;
    private final JTextField usernameField = new JTextField(20);
    private final JPasswordField passwordField = new JPasswordField(20);

    public LoginFrame(AuthenticationService authenticationService, ExamService examService) {
        this.authenticationService = authenticationService;
        this.examService = examService;
        setTitle("Online Examination System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 330);
        setLocationRelativeTo(null);
        buildUi();
    }

    private void buildUi() {
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(28, 42, 28, 42));
        JLabel heading = new JLabel("ONLINE EXAMINATION SYSTEM", JLabel.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 21));
        content.add(heading, BorderLayout.NORTH);
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 6, 8, 6);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.gridx = 0;
        constraints.gridy = 0;
        form.add(new JLabel("Username:"), constraints);
        constraints.gridx = 1;
        form.add(usernameField, constraints);
        constraints.gridx = 0;
        constraints.gridy = 1;
        form.add(new JLabel("Password:"), constraints);
        constraints.gridx = 1;
        form.add(passwordField, constraints);
        content.add(form, BorderLayout.CENTER);
        JPanel buttons = new JPanel();
        JButton loginButton = new JButton("LOGIN");
        JButton exitButton = new JButton("EXIT");
        loginButton.addActionListener(e -> login());
        exitButton.addActionListener(e -> System.exit(0));
        buttons.add(loginButton);
        buttons.add(exitButton);
        content.add(buttons, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(loginButton);
        add(content);
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty()) {
            showError("Username cannot be empty.");
            return;
        }
        if (password.isEmpty()) {
            showError("Password cannot be empty.");
            return;
        }
        User user = authenticationService.authenticate(username, password);
        if (user == null) {
            showError("Invalid username or password.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Login successful!", "Welcome", JOptionPane.INFORMATION_MESSAGE);
        new ProfileFrame(user, authenticationService, examService).setVisible(true);
        dispose();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Login", JOptionPane.WARNING_MESSAGE);
    }
}